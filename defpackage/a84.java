package defpackage;

import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes.dex */
public final class a84 implements xh6 {
    public static final int[] d = {8, 13, 11, 2, 0, 1, 7};
    public s1e b;
    public boolean c;

    public static void a(ArrayList arrayList, int i) {
        if (xie.v(i, 0, 7, d) == -1 || arrayList.contains(Integer.valueOf(i))) {
            return;
        }
        arrayList.add(Integer.valueOf(i));
    }

    public qt0 b(int i, xu5 xu5Var, boolean z, ArrayList arrayList, bpe bpeVar) {
        e75 ny5Var;
        String str = xu5Var.m;
        if (!c49.j(str)) {
            if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                ny5Var = new yw7(this.c ? 1 : 3, this.b);
            } else if (Objects.equals(str, "image/jpeg")) {
                ny5Var = new l94(1);
            } else if (Objects.equals(str, "image/png")) {
                ny5Var = new ro0(1);
            } else {
                int i2 = z ? 4 : 0;
                if (!this.c) {
                    i2 |= 32;
                }
                ny5Var = new ny5(this.b, i2, null, arrayList, bpeVar);
            }
        } else {
            if (!this.c) {
                return null;
            }
            ny5Var = new m1e(this.b.d(xu5Var), xu5Var);
        }
        if (this.c && !c49.j(str) && !(ny5Var.m() instanceof ny5) && !(ny5Var.m() instanceof yw7)) {
            ny5Var = new v1e(ny5Var, this.b);
        }
        return new qt0(ny5Var, i, xu5Var);
    }

    public xu5 c(xu5 xu5Var) {
        String str;
        if (!this.c || !this.b.b(xu5Var)) {
            return xu5Var;
        }
        uu5 uu5VarA = xu5Var.a();
        uu5VarA.m = c49.l("application/x-media3-cues");
        uu5VarA.G = this.b.e(xu5Var);
        StringBuilder sb = new StringBuilder();
        sb.append(xu5Var.n);
        String str2 = xu5Var.j;
        if (str2 != null) {
            str = " " + str2;
        } else {
            str = "";
        }
        sb.append(str);
        uu5VarA.i = sb.toString();
        uu5VarA.r = Long.MAX_VALUE;
        return uu5VarA.a();
    }
}
