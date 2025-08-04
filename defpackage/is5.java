package defpackage;

/* loaded from: classes.dex */
public final class is5 implements saf {
    public final /* synthetic */ int a;
    public final /* synthetic */ s16 b;

    public /* synthetic */ is5(int i, s16 s16Var) {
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
