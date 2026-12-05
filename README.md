# yocto-assignments-base
Base repository for AESD Yocto assignments

See lecture notes for details about content

# Setup

Run `./setup.sh` to setup the repository for builds

# Building

Run `./build.sh` to build the repository (after customizing per assignment instructions)

# Running the example image

Run `./runqemu.sh` to run the image in qemu

## Checking for kernel memory leaks with Kmemleak

Build the Kmemleak-enabled image and run the Assignment 8 tests in QEMU from the repository root.

```bash
./full-test.sh --kmemleak
```

To build the image separately and test it later, run the following commands in order.

```bash
./build.sh --kmemleak
SKIP_BUILD=1 ./full-test.sh --kmemleak
```

For a direct BitBake build, pass `-R /absolute/path/to/meta-aesd/conf/kmemleak/kmemleak.conf` when building `core-image-aesd` in the initialized build environment. The build also includes `kmemleak-test`, a module that deliberately leaks memory for a separate check of the detector.

The test runner clears boot-time findings before running the tests and scans for suspected kernel leaks before shutting down QEMU. It prints the report to the terminal and appends it to `test.sh.log`. Find the line number of the latest report with this command.

```bash
grep -n 'Kmemleak report after Assignment 8 tests' test.sh.log | tail -n 1
```

`No suspected kernel leaks reported.` means the scan found no suspects. Suspected leaks are logged for review. A scan that fails to initialize or return a report fails the test.
