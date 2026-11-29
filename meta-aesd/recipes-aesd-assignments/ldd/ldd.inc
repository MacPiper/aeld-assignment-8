LICENSE = "LDD3"
LIC_FILES_CHKSUM = "file://LICENSE;md5=f098732a73b5f6f3430472f5b094ffdb"
NO_GENERIC_LICENSE[LDD3] = "LICENSE"

SRC_URI = "git://git@github.com/MacPiper/aeld-assignment-7.git;protocol=ssh;branch=kernel-6.18-updates"
SRCREV = "3a088c90c77b5d48cc4dd04a04a4535fe8a1ee6f"
PV = "1.0+git"

inherit module update-rc.d

EXTRA_OEMAKE += "-C ${STAGING_KERNEL_DIR} M=${B}"
MAKE_TARGETS = "modules"

INITSCRIPT_PACKAGES = "${PN}"
FILES:${PN} += "${INIT_D_DIR}/${INITSCRIPT_NAME}"
RDEPENDS:${PN} += "kmod"
