package defpackage;

import org.apache.http.client.methods.HttpHead;
import org.apache.http.message.BasicHeaderValueFormatter;
import org.apache.http.protocol.HTTP;

/* loaded from: classes.dex */
public abstract class im6 {
    static {
        new uu0(BasicHeaderValueFormatter.UNSAFE_CHARS.getBytes(e22.a)).b = BasicHeaderValueFormatter.UNSAFE_CHARS;
        new uu0("\t ,=".getBytes(e22.a)).b = "\t ,=";
    }

    public static final boolean a(xbc xbcVar) {
        if (hhd.f(xbcVar.a.c, HttpHead.METHOD_NAME)) {
            return false;
        }
        int i = xbcVar.o;
        if (((i >= 100 && i < 200) || i == 204 || i == 304) && nze.j(xbcVar) == -1) {
            String strA = xbcVar.Y.a(HTTP.TRANSFER_ENCODING);
            if (strA == null) {
                strA = null;
            }
            if (!HTTP.CHUNK_CODING.equalsIgnoreCase(strA)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /* JADX WARN: Type inference failed for: r23v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(defpackage.oa2 r35, defpackage.sm6 r36, defpackage.ye6 r37) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.im6.b(oa2, sm6, ye6):void");
    }
}
