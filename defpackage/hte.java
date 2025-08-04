package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class hte {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final o39 b;
    public volatile int c = 0;

    public hte(o39 o39Var, int i) {
        this.b = o39Var;
        this.a = i;
    }

    public final int a(int i) {
        g39 g39VarC = c();
        int iA = g39VarC.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) g39VarC.o;
        int i2 = iA + g39VarC.a;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final int b() {
        g39 g39VarC = c();
        int iA = g39VarC.a(16);
        if (iA == 0) {
            return 0;
        }
        int i = iA + g39VarC.a;
        return ((ByteBuffer) g39VarC.o).getInt(((ByteBuffer) g39VarC.o).getInt(i) + i);
    }

    public final g39 c() {
        ThreadLocal threadLocal = d;
        g39 g39Var = (g39) threadLocal.get();
        if (g39Var == null) {
            g39Var = new g39();
            threadLocal.set(g39Var);
        }
        h39 h39Var = this.b.a;
        int iA = h39Var.a(6);
        if (iA != 0) {
            int i = iA + h39Var.a;
            int i2 = (this.a * 4) + ((ByteBuffer) h39Var.o).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) h39Var.o).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) h39Var.o;
            g39Var.o = byteBuffer;
            if (byteBuffer != null) {
                g39Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                g39Var.b = i4;
                g39Var.c = ((ByteBuffer) g39Var.o).getShort(i4);
            } else {
                g39Var.a = 0;
                g39Var.b = 0;
                g39Var.c = 0;
            }
        }
        return g39Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        g39 g39VarC = c();
        int iA = g39VarC.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) g39VarC.o).getInt(iA + g39VarC.a) : 0));
        sb.append(", codepoints:");
        int iB = b();
        for (int i = 0; i < iB; i++) {
            sb.append(Integer.toHexString(a(i)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
