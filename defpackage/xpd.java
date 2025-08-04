package defpackage;

/* loaded from: classes2.dex */
public final class xpd implements saf {
    public final /* synthetic */ int a;
    public final /* synthetic */ s16 b;

    public /* synthetic */ xpd(int i, s16 s16Var) {
        this.a = i;
        this.b = s16Var;
    }

    @Override // defpackage.saf
    public final taf a(Class cls) {
        switch (this.a) {
        }
        return (taf) cls.cast(this.b.invoke());
    }
}
