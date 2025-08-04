package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class a44 implements lh7, ld8 {
    public final /* synthetic */ float a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a44(Object obj, float f) {
        this.b = obj;
        this.a = f;
    }

    @Override // defpackage.ld8
    public void b(ic8 ic8Var) {
        ((md8) this.b).f.s.setPlaybackSpeed(this.a);
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        ((hd) obj).n0((gd) this.b, this.a);
    }
}
