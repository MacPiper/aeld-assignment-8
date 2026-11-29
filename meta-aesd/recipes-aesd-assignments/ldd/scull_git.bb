SUMMARY = "LDD3 scull kernel module and init script"

require ldd.inc

SRC_URI += "file://scull-init"
B = "${S}/scull"

INITSCRIPT_NAME = "scull"

FILES:${PN} += "${bindir}/scull_load ${bindir}/scull_unload"

do_install:append() {
    install -d "${D}${bindir}"
    install -m 0755 "${B}/scull_load" "${B}/scull_unload" "${D}${bindir}/"
    install -Dm 0755 "${UNPACKDIR}/scull-init" "${D}${INIT_D_DIR}/${INITSCRIPT_NAME}"
}
