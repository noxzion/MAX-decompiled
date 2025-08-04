package defpackage;

import one.me.sdk.arch.Widget;

/* loaded from: classes2.dex */
public final class hrf implements t97 {
    public taf a;
    public final /* synthetic */ Widget b;
    public final /* synthetic */ Class c;

    public hrf(Widget widget, Class cls) {
        this.b = widget;
        this.c = cls;
    }

    @Override // defpackage.t97
    public final boolean a() {
        return this.a != null;
    }

    @Override // defpackage.t97
    public final Object getValue() {
        taf tafVar = this.a;
        if (tafVar != null) {
            return tafVar;
        }
        taf tafVarA = this.b.getViewModelStore().a(this.c);
        this.a = tafVarA;
        return tafVarA;
    }
}
