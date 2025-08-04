package defpackage;

/* loaded from: classes2.dex */
public final class l06 implements kq6 {
    public static final l06 a = new l06();
    public static final byte[] b;
    public static final byte[] c;
    public static final int d;

    static {
        int length = "<svg".getBytes(e22.b).length;
        b = e07.b("<svg");
        c = e07.b("<?xm");
        d = length;
    }

    @Override // defpackage.kq6
    public final lq6 a(int i, byte[] bArr) {
        return (e07.x(bArr, b, 0) || e07.x(bArr, c, 0)) ? gp0.g : lq6.c;
    }

    @Override // defpackage.kq6
    public final int b() {
        return d;
    }
}
