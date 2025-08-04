package defpackage;

import java.util.Collections;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ou implements mc9 {
    public final /* synthetic */ grd a = hrd.a(Collections.singletonList(new qg6()));
    public final /* synthetic */ fw b;

    public ou(fw fwVar) {
        this.b = fwVar;
    }

    @Override // defpackage.lc9, defpackage.rj5
    public final Object a(Object obj, Continuation continuation) {
        this.a.setValue((List) obj);
        return jue.a;
    }

    @Override // defpackage.mc9
    public final boolean b(Object obj, Object obj2) {
        grd grdVar = this.a;
        grdVar.getClass();
        return grdVar.m((List) obj, (List) obj2);
    }

    @Override // defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) throws Throwable {
        this.a.c(rj5Var, continuation);
        return pu3.a;
    }

    @Override // defpackage.mc9, defpackage.zqd
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final List getValue() {
        return (List) this.a.getValue();
    }

    @Override // defpackage.lc9
    public final void f() {
        this.a.f();
        throw null;
    }

    @Override // defpackage.lc9
    public final boolean g(Object obj) {
        this.a.setValue((List) obj);
        return true;
    }

    @Override // defpackage.lc9
    public final zqd i() {
        return this.a.i();
    }

    @Override // defpackage.mc9
    public final void setValue(Object obj) {
        this.a.m(null, (List) obj);
    }
}
