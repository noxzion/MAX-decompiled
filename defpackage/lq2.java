package defpackage;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class lq2 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ t97 b;

    public /* synthetic */ lq2(int i, t97 t97Var) {
        this.a = i;
        this.b = t97Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(((rq2) this.b.getValue()).a().b());
            default:
                t97 t97Var = this.b;
                uye uyeVarH = ((rf4) t97Var.getValue()).h();
                uye uyeVarH2 = ((rf4) t97Var.getValue()).h();
                uye uyeVarH3 = ((rf4) t97Var.getValue()).h();
                uye uyeVarH4 = ((rf4) t97Var.getValue()).h();
                StringBuilder sb = new StringBuilder("OKMessages/");
                sb.append(uyeVarH.b);
                sb.append(" (");
                sb.append(uyeVarH2.e);
                sb.append("; ");
                sb.append(uyeVarH3.h);
                sb.append("; ");
                String strL = wn6.l(sb, uyeVarH4.i, ")");
                try {
                    return URLEncoder.encode(strL, Charset.defaultCharset().name());
                } catch (UnsupportedEncodingException unused) {
                    return strL;
                }
        }
    }
}
