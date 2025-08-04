package defpackage;

/* loaded from: classes.dex */
public final class n84 implements kq6 {
    public static final byte[] b = {-1, -40, -1};
    public static final int c = 3;
    public static final byte[] d = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final int e = 8;
    public static final byte[] f = e07.b("GIF87a");
    public static final byte[] g = e07.b("GIF89a");
    public static final byte[] h;
    public static final int i;
    public static final byte[] j;
    public static final int k;
    public static final byte[] l;
    public static final byte[][] m;
    public static final byte[] n;
    public static final byte[] o;
    public static final int p;
    public static final byte[] q;
    public static final byte[] r;
    public static final byte[] s;
    public final int a;

    static {
        byte[] bArrB = e07.b("BM");
        h = bArrB;
        i = bArrB.length;
        j = new byte[]{0, 0, 1, 0};
        k = 4;
        l = e07.b("ftyp");
        m = new byte[][]{e07.b("heic"), e07.b("heix"), e07.b("hevc"), e07.b("hevx"), e07.b("mif1"), e07.b("msf1")};
        n = new byte[]{73, 73, 42, 0};
        o = new byte[]{77, 77, 0, 42};
        p = 4;
        q = new byte[]{3, 0, 8, 0};
        r = e07.b("ftyp");
        s = e07.b("avif");
    }

    public n84() {
        Integer num;
        Integer[] numArr = {21, 20, Integer.valueOf(c), Integer.valueOf(e), 6, Integer.valueOf(i), Integer.valueOf(k), 12, 4, 12};
        if (numArr.length == 0) {
            num = null;
        } else {
            Integer num2 = numArr[0];
            int i2 = 1;
            int length = numArr.length - 1;
            if (1 <= length) {
                while (true) {
                    Integer num3 = numArr[i2];
                    num2 = num2.compareTo(num3) < 0 ? num3 : num2;
                    if (i2 == length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            num = num2;
        }
        if (num == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this.a = num.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00c4  */
    @Override // defpackage.kq6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.lq6 a(int r11, byte[] r12) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n84.a(int, byte[]):lq6");
    }

    @Override // defpackage.kq6
    public final int b() {
        return this.a;
    }
}
