package defpackage;

/* loaded from: classes2.dex */
public final class od7 extends ibe {
    public final boolean o;

    public od7(String str, boolean z) {
        super((dfa) null);
        this.o = z;
        s("link", str);
    }

    @Override // defpackage.ibe
    public final short N() {
        jk9 jk9Var = dfa.c;
        return (short) 89;
    }

    @Override // defpackage.ibe
    public final boolean V() {
        return !this.o;
    }
}
