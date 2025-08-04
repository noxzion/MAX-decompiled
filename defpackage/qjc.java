package defpackage;

import androidx.media3.transformer.ExportException;
import java.util.List;

/* loaded from: classes.dex */
public abstract class qjc {
    public final ad9 a;
    public final int b;
    public final a39 c;
    public boolean d;

    public qjc(xu5 xu5Var, ad9 ad9Var) {
        this.a = ad9Var;
        this.c = xu5Var.k;
        this.b = pfa.r(xu5Var.n);
    }

    public static String i(xu5 xu5Var, List list) throws ExportException {
        String str;
        String str2 = xu5Var.n;
        oyb.g(str2);
        boolean zK = c49.k(str2);
        ft6 ft6Var = new ft6(4);
        ft6Var.j(str2);
        if (zK) {
            ft6Var.j("video/hevc");
            ft6Var.j("video/avc");
        }
        ft6Var.k(list);
        ws6 ws6VarA = ft6Var.l().a();
        int i = 0;
        while (true) {
            int size = ws6VarA.size();
            z23 z23Var = xu5Var.A;
            if (i >= size) {
                boolean zK2 = c49.k(str2);
                if (zK2 && z23.g(z23Var)) {
                    str = "No MIME type is supported by both encoder and muxer. Requested HDR colorInfo: " + z23Var;
                } else {
                    str = "No MIME type is supported by both encoder and muxer.";
                }
                throw ExportException.c(new IllegalArgumentException(str), 4003, new od3(xu5Var.toString(), null, zK2, false));
            }
            String str3 = (String) ws6VarA.get(i);
            if (list.contains(str3)) {
                if (zK && z23.g(z23Var)) {
                    if (!by4.g(str3, z23Var).isEmpty()) {
                        return str3;
                    }
                } else if (!by4.f(str3).isEmpty()) {
                    return str3;
                }
            }
            i++;
        }
    }

    public abstract ob6 j(gs4 gs4Var, xu5 xu5Var, int i);

    public abstract n24 k();

    public abstract xu5 l();

    public abstract boolean m();

    public boolean n() {
        return false;
    }

    public abstract void o();

    public abstract void p();
}
