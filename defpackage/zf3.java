package defpackage;

import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class zf3 {
    public final t97 a;
    public final t97 b;

    public zf3(t97 t97Var, t97 t97Var2) {
        this.a = t97Var;
        this.b = t97Var2;
    }

    public final String a(tf3 tf3Var, q00 q00Var) {
        if (tf3Var != null) {
            return tf3Var.q(((lqc) ((f03) this.b.getValue())).p(), fj0.c);
        }
        if (q00Var.d.length() > 0) {
            String str = q00Var.g;
            int length = str.length();
            String str2 = q00Var.h;
            if (length > 0 || str2.length() > 0) {
                if (str2.length() != 0) {
                    str = str2;
                }
                return at7.y(str);
            }
        }
        return null;
    }

    public final tf3 b(q00 q00Var) {
        long j = q00Var.b;
        if (j == 0) {
            return null;
        }
        di3 di3Var = ((ap3) this.a.getValue()).a;
        tf3 tf3VarI = (tf3) di3Var.a.get(Long.valueOf(j));
        if (tf3VarI == null) {
            tf3VarI = di3Var.i(j, false);
        }
        if (tf3VarI == null || tf3VarI.w() || tf3VarI.k() != 0) {
            return null;
        }
        return tf3VarI;
    }

    public final CharSequence c(q00 q00Var) {
        tf3 tf3VarB = b(q00Var);
        if (tf3VarB != null && ((String) tf3VarB.m()).length() > 0) {
            return tf3VarB.m();
        }
        String str = q00Var.d;
        if (str.length() <= 0) {
            return t5a.b("Unknown", null);
        }
        Pattern pattern = t5a.a;
        return t5a.b(str, q00Var.e);
    }
}
