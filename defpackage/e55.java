package defpackage;

/* loaded from: classes.dex */
public final class e55 {
    public final uoe a;
    public final int[] b;

    public e55(uoe uoeVar, int[] iArr) {
        if (iArr.length == 0) {
            ez3.B("Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = uoeVar;
        this.b = iArr;
    }
}
