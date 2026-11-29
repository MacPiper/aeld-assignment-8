LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "git://git@github.com/cu-ecen-aeld/assignments-3-and-later-MacPiper;protocol=ssh;branch=main"
SRCREV = "a7f9a72d325cfcf4c9cedab230c2c59eebfe8880"
PV = "1.0+git${SRCPV}"

INITSCRIPT_PACKAGES = "${PN}"
