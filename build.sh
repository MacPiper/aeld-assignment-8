#!/bin/bash

set -e

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

# Preserve the arguments before init-build-env resets them.
bitbake_args=()
if [[ ${1:-} == --kmemleak ]]; then
    bitbake_args=(-R "${SCRIPT_DIR}/meta-aesd/conf/kmemleak/kmemleak.conf")
    shift
fi
bitbake_args+=("$@")

INIT_ENV_SCRIPT="${SCRIPT_DIR}/bitbake-builds/yocto-assignments-wrynose/build/init-build-env"
if [ ! -e "${INIT_ENV_SCRIPT}" ]; then
    "${SCRIPT_DIR}/setup.sh"
fi

source "${INIT_ENV_SCRIPT}"

bitbake "${bitbake_args[@]}" core-image-aesd
