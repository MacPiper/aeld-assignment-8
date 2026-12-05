#!/bin/bash

testdir=$1
script_dir="${testdir}/assignment-autotest/test/assignment8-yocto"
source "${script_dir}/script-helpers" || exit 1
cd "$testdir" || exit 1

if [[ ${SKIP_BUILD:-0} -eq 0 ]]; then
    before_script
    ./build.sh --kmemleak || exit $?
fi

if [[ ${DO_VALIDATE:-1} -ne 1 ]]; then
    exit 0
fi

./runqemu.sh &
qemu_pid=$!
stop_qemu() {
    kill "$qemu_pid" 2>/dev/null
    wait "$qemu_pid" 2>/dev/null
}
trap stop_qemu EXIT
trap 'exit 130' INT
trap 'exit 143' TERM
wait_for_qemu

ssh_cmd 'sh -s' <<'GUEST' || add_validate_error "Could not initialize Kmemleak"
set -e
grep -q ' /sys/kernel/debug debugfs ' /proc/mounts ||
    mount -t debugfs none /sys/kernel/debug
echo scan > /sys/kernel/debug/kmemleak
echo clear > /sys/kernel/debug/kmemleak
GUEST

validate_assignment7_qemu
add_to_rootfs "${script_dir}/drivertest.sh" /usr/bin
validate_driver_assignment8
validate_application_assignment8 "$script_dir"

echo "Kmemleak report after Assignment 8 tests"
# Linux 6.18 only reports objects that are at least five seconds old.
if report=$(ssh_cmd 'sh -s' <<'GUEST'
set -e
sleep 6
echo scan > /sys/kernel/debug/kmemleak
cat /sys/kernel/debug/kmemleak
GUEST
); then
    printf '%s\n' "${report:-No suspected kernel leaks reported.}"
else
    add_validate_error "Could not collect the Kmemleak report"
fi

if [[ -n ${validate_error} ]]; then
    echo "Validation failed with error list ${validate_error}"
    exit 1
fi
