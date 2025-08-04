package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.arch.Widget;

/* loaded from: classes2.dex */
public final /* synthetic */ class odc implements u16 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ odc(udc udcVar, String str, int i) {
        this.c = udcVar;
        this.o = str;
        this.b = i;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                udc udcVar = (udc) this.c;
                udcVar.getClass();
                return udc.g(udcVar, (String) this.o, this.b, (Continuation) obj);
            default:
                return Widget.childRouter$lambda$10((Widget) this.c, this.b, (u16) this.o, (sgc) obj);
        }
    }

    public /* synthetic */ odc(Widget widget, int i, u16 u16Var) {
        this.c = widget;
        this.b = i;
        this.o = u16Var;
    }
}
