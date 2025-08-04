package defpackage;

import one.me.sdk.arch.Widget;

/* loaded from: classes.dex */
public final class xaf implements t97 {
    public final Object X;
    public Object Y;
    public final /* synthetic */ int a = 1;
    public final s16 b;
    public Object c;
    public final Object o;

    public xaf(xy2 xy2Var, imc imcVar, s16 s16Var, imc imcVar2) {
        this.c = xy2Var;
        this.b = imcVar;
        this.o = s16Var;
        this.X = imcVar2;
    }

    @Override // defpackage.t97
    public final boolean a() {
        switch (this.a) {
            case 0:
                if (((uaf) this.Y) != null) {
                }
                break;
            default:
                if (((taf) this.c) != null) {
                }
                break;
        }
        return false;
    }

    @Override // defpackage.t97
    public final Object getValue() {
        switch (this.a) {
            case 0:
                uaf uafVar = (uaf) this.Y;
                if (uafVar != null) {
                    return uafVar;
                }
                uaf uafVarA = new fzd((bbf) this.b.invoke(), (zaf) ((s16) this.o).invoke(), (hw3) ((s16) this.X).invoke()).a((xy2) ((w67) this.c));
                this.Y = uafVarA;
                return uafVarA;
            default:
                taf tafVarA = (taf) this.c;
                if (tafVarA == null) {
                    Widget widgetM37findWidgetByScopeIdiP7A0G4 = ((Widget) this.o).m37findWidgetByScopeIdiP7A0G4((String) this.X);
                    if (widgetM37findWidgetByScopeIdiP7A0G4 != null) {
                        String str = ((Widget) this.o).tag;
                        Class cls = (Class) this.Y;
                        fn6 fn6Var = udd.e;
                        if (fn6Var != null && fn6Var.c()) {
                            fn6Var.d(tn7.X, str, wn6.i("Found vm=", cls.getCanonicalName(), " in parent scope, trying to access it"), null);
                        }
                        tafVarA = widgetM37findWidgetByScopeIdiP7A0G4.getViewModelStore().a((Class) this.Y);
                    } else {
                        String str2 = ((Widget) this.o).tag;
                        Class cls2 = (Class) this.Y;
                        s16 s16Var = this.b;
                        fn6 fn6Var2 = udd.e;
                        if (fn6Var2 != null && fn6Var2.c()) {
                            fn6Var2.d(tn7.X, str2, "Not found vm=" + cls2.getCanonicalName() + " in parent scope, trying to create it via fabric=" + s16Var, null);
                        }
                        s16 s16Var2 = this.b;
                        tafVarA = s16Var2 != null ? (taf) s16Var2.invoke() : null;
                    }
                    String str3 = (String) this.X;
                    if (tafVarA == null) {
                        throw new IllegalArgumentException(i0e.D("\n                    Cant find widget by given scopeId=" + wn6.i("ScopeId(value=", str3, ")") + "!\n                    \n                    Please, either register such widget in hierarchy before lookup, or provide default factory for such VM\n                    ").toString());
                    }
                    this.c = tafVarA;
                }
                return tafVarA;
        }
    }

    public xaf(Widget widget, String str, Class cls, s16 s16Var) {
        this.o = widget;
        this.X = str;
        this.Y = cls;
        this.b = s16Var;
    }
}
