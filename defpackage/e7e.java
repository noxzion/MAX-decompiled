package defpackage;

/* loaded from: classes2.dex */
public final class e7e implements d7e {
    public u16 a;
    public s16 b;

    @Override // defpackage.d7e
    public final s16 getOnRequestInterceptTouchEvent() {
        return this.b;
    }

    @Override // defpackage.d7e
    public final u16 getOnTouch() {
        return this.a;
    }

    @Override // defpackage.d7e
    public final void setOnRequestInterceptTouchEvent(s16 s16Var) {
        this.b = s16Var;
    }

    @Override // defpackage.d7e
    public final void setOnTouch(u16 u16Var) {
        this.a = u16Var;
    }
}
