package defpackage;

import android.content.Context;
import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class t79 {
    public final long a;
    public final long b;
    public final xu5 c;
    public final xu5 d;

    public t79(long j, long j2, xu5 xu5Var, xu5 xu5Var2) {
        this.a = j;
        this.b = j2;
        this.c = xu5Var;
        this.d = xu5Var2;
    }

    public static t79 a(Context context, long j, String str) {
        long j2;
        xu5 xu5Var;
        xu5 xu5Var2;
        String str2;
        q79 q79Var = new q79(16, s1e.W);
        s79 s79Var = new s79();
        h64 h64Var = new h64(context);
        Map mapEmptyMap = Collections.emptyMap();
        Uri uri = Uri.parse(str);
        oyb.m(uri, "The uri must be set.");
        try {
            long jG = h64Var.G(new yz3(uri, 0L, 1, null, mapEmptyMap, 0L, -1L, null, 0, null));
            oyb.k(jG != 0);
            String str3 = "The uri must be set.";
            r74 r74Var = new r74(h64Var, 0L, jG);
            oyb.j("The MP4 file is invalid", q79Var.n(r74Var));
            q79Var.S(s79Var);
            le4 le4Var = new le4();
            r74 r74Var2 = r74Var;
            while (!s79Var.c) {
                int iG = q79Var.g(r74Var2, le4Var);
                if (iG == 1) {
                    h64Var.close();
                    Map mapEmptyMap2 = Collections.emptyMap();
                    Uri uri2 = Uri.parse(str);
                    long j3 = le4Var.a;
                    str2 = str3;
                    oyb.m(uri2, str2);
                    long jG2 = h64Var.G(new yz3(uri2, 0L, 1, null, mapEmptyMap2, j3, -1L, null, 0, null));
                    if (jG2 != -1) {
                        jG2 += le4Var.a;
                    }
                    r74Var2 = new r74(h64Var, le4Var.a, jG2);
                } else {
                    str2 = str3;
                    if (iG == -1 && !s79Var.c) {
                        throw new IllegalStateException("The MP4 file is invalid");
                    }
                }
                str3 = str2;
            }
            long j4 = q79Var.N0;
            int i = s79Var.a;
            HashMap map = (HashMap) s79Var.o;
            if (i != -1) {
                r79 r79Var = (r79) map.get(2);
                r79Var.getClass();
                xu5 xu5Var3 = r79Var.a;
                xu5Var3.getClass();
                oyb.k(j4 != -9223372036854775807L);
                long j5 = q79Var.i(s79Var.a, j4).a.a;
                if (j != -9223372036854775807L) {
                    ttc ttcVarI = q79Var.i(s79Var.a, j);
                    long j6 = ttcVarI.a.a;
                    if (j == j6) {
                        xu5Var = xu5Var3;
                        j2 = j6;
                    } else {
                        j6 = ttcVarI.b.a;
                        if (j <= j6) {
                            xu5Var = xu5Var3;
                            j2 = j6;
                        } else {
                            j2 = Long.MIN_VALUE;
                            xu5Var = xu5Var3;
                        }
                    }
                } else {
                    xu5Var = xu5Var3;
                    j2 = -9223372036854775807L;
                }
            } else {
                j2 = -9223372036854775807L;
                xu5Var = null;
            }
            if (s79Var.b != -1) {
                r79 r79Var2 = (r79) map.get(1);
                r79Var2.getClass();
                xu5 xu5Var4 = r79Var2.a;
                xu5Var4.getClass();
                xu5Var2 = xu5Var4;
            } else {
                xu5Var2 = null;
            }
            t79 t79Var = new t79(j4, j2, xu5Var, xu5Var2);
            vx3.i(h64Var);
            return t79Var;
        } catch (Throwable th) {
            vx3.i(h64Var);
            throw th;
        }
    }
}
