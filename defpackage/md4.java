package defpackage;

/* loaded from: classes2.dex */
public enum md4 {
    REGULAR((byte) 0),
    DELAYED((byte) 1);

    public static final xhd o = new xhd();
    public final byte a;
    public final r7e b;
    public final r7e c;

    md4(byte b) {
        this.a = b;
        final int i = 0;
        this.b = new r7e(new s16(this) { // from class: ld4
            public final /* synthetic */ md4 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return Boolean.valueOf(this.b == md4.REGULAR);
                    default:
                        return Boolean.valueOf(this.b == md4.DELAYED);
                }
            }
        });
        final int i2 = 1;
        this.c = new r7e(new s16(this) { // from class: ld4
            public final /* synthetic */ md4 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(this.b == md4.REGULAR);
                    default:
                        return Boolean.valueOf(this.b == md4.DELAYED);
                }
            }
        });
    }

    public final boolean a() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    public final boolean b() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }
}
