SUMMARY = "LDD3 miscellaneous kernel modules and init script"

require ldd.inc

SRC_URI += "file://misc-modules-init"
B = "${S}/misc-modules"

INITSCRIPT_NAME = "misc-modules"
# The Assignment 7 test looks for the hello greeting in the last three kernel log lines.
INITSCRIPT_PARAMS = "defaults 99 20"

FILES:${PN} += "${bindir}/module_load ${bindir}/module_unload"

do_install:append() {
    install -d "${D}${bindir}"
    install -m 0755 "${B}/module_load" "${B}/module_unload" "${D}${bindir}/"
    install -Dm 0755 "${UNPACKDIR}/misc-modules-init" "${D}${INIT_D_DIR}/${INITSCRIPT_NAME}"
}
