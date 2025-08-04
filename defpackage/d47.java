package defpackage;

/* loaded from: classes.dex */
public final class d47 extends t37 {
    public final /* synthetic */ int b;
    public final zvc c;
    public final /* synthetic */ i47 o;

    public /* synthetic */ d47(i47 i47Var, zvc zvcVar, int i) {
        this.b = i;
        this.o = i47Var;
        this.c = zvcVar;
    }

    @Override // defpackage.t37
    public final boolean c() {
        switch (this.b) {
        }
        return false;
    }

    @Override // defpackage.t37
    public final void d(Throwable th) {
        switch (this.b) {
            case 0:
                i47 i47Var = this.o;
                Object state$kotlinx_coroutines_core = i47Var.getState$kotlinx_coroutines_core();
                if (!(state$kotlinx_coroutines_core instanceof r73)) {
                    state$kotlinx_coroutines_core = j47.a(state$kotlinx_coroutines_core);
                }
                ((yvc) this.c).g(i47Var, state$kotlinx_coroutines_core);
                break;
            default:
                ((yvc) this.c).g(this.o, jue.a);
                break;
        }
    }
}
