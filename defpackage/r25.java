package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public final class r25 {
    public final int a;
    public final int b;
    public final long c;
    public final byte[] d;

    public r25(int i, byte[] bArr, int i2) {
        this(-1L, bArr, i, i2);
    }

    public static r25 a(String str) {
        byte[] bytes = str.concat("\u0000").getBytes(v25.Z);
        return new r25(2, bytes, bytes.length);
    }

    public static r25 b(long j, ByteOrder byteOrder) {
        return c(new long[]{j}, byteOrder);
    }

    public static r25 c(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[v25.Q[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j : jArr) {
            byteBufferWrap.putInt((int) j);
        }
        return new r25(4, byteBufferWrap.array(), jArr.length);
    }

    public static r25 d(t25[] t25VarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[v25.Q[5] * t25VarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (t25 t25Var : t25VarArr) {
            byteBufferWrap.putInt((int) t25Var.a);
            byteBufferWrap.putInt((int) t25Var.b);
        }
        return new r25(5, byteBufferWrap.array(), t25VarArr.length);
    }

    public static r25 e(int i, ByteOrder byteOrder) {
        return f(new int[]{i}, byteOrder);
    }

    public static r25 f(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[v25.Q[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i : iArr) {
            byteBufferWrap.putShort((short) i);
        }
        return new r25(3, byteBufferWrap.array(), iArr.length);
    }

    public final double g(ByteOrder byteOrder) {
        Object objJ = j(byteOrder);
        if (objJ == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objJ instanceof String) {
            return Double.parseDouble((String) objJ);
        }
        if (objJ instanceof long[]) {
            if (((long[]) objJ).length == 1) {
                return r3[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objJ instanceof int[]) {
            if (((int[]) objJ).length == 1) {
                return r3[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objJ instanceof double[]) {
            double[] dArr = (double[]) objJ;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objJ instanceof t25[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        t25[] t25VarArr = (t25[]) objJ;
        if (t25VarArr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        t25 t25Var = t25VarArr[0];
        return t25Var.a / t25Var.b;
    }

    public final int h(ByteOrder byteOrder) {
        Object objJ = j(byteOrder);
        if (objJ == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objJ instanceof String) {
            return Integer.parseInt((String) objJ);
        }
        if (objJ instanceof long[]) {
            long[] jArr = (long[]) objJ;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objJ instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objJ;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public final String i(ByteOrder byteOrder) {
        Object objJ = j(byteOrder);
        if (objJ == null) {
            return null;
        }
        if (objJ instanceof String) {
            return (String) objJ;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (objJ instanceof long[]) {
            long[] jArr = (long[]) objJ;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objJ instanceof int[]) {
            int[] iArr = (int[]) objJ;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objJ instanceof double[]) {
            double[] dArr = (double[]) objJ;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(objJ instanceof t25[])) {
            return null;
        }
        t25[] t25VarArr = (t25[]) objJ;
        while (i < t25VarArr.length) {
            sb.append(t25VarArr[i].a);
            sb.append('/');
            sb.append(t25VarArr[i].b);
            i++;
            if (i != t25VarArr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:59|(2:61|(2:62|(2:64|(2:148|66)(1:67))(2:149|68)))|69|(2:71|(6:151|73|79|123|80|81)(3:74|(2:76|153)(2:77|152)|78))|150|79|123|80|81) */
    /* JADX WARN: Type inference failed for: r12v10, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.io.Serializable, long[]] */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.io.Serializable, t25[]] */
    /* JADX WARN: Type inference failed for: r12v13, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r12v14, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r12v15, types: [java.io.Serializable, t25[]] */
    /* JADX WARN: Type inference failed for: r12v16, types: [double[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r12v17, types: [double[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.io.Serializable j(java.nio.ByteOrder r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r25.j(java.nio.ByteOrder):java.io.Serializable");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(v25.P[this.a]);
        sb.append(", data length:");
        return wn6.j(sb, this.d.length, ")");
    }

    public r25(long j, byte[] bArr, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = bArr;
    }
}
