package defpackage;

/* loaded from: classes.dex */
public abstract class ihb extends lhb implements i77 {
    @Override // defpackage.mn1
    public v67 computeReflected() {
        m7c.a.getClass();
        return this;
    }

    @Override // defpackage.i77
    public Object getDelegate() {
        return ((i77) getReflected()).getDelegate();
    }

    public /* bridge */ /* synthetic */ g77 getGetter() {
        mo4getGetter();
        return null;
    }

    @Override // defpackage.s16
    public Object invoke() {
        return get();
    }

    @Override // defpackage.i77
    /* renamed from: getGetter, reason: collision with other method in class */
    public h77 mo4getGetter() {
        ((i77) getReflected()).mo4getGetter();
        return null;
    }
}
