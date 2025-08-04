package defpackage;

import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* loaded from: classes.dex */
public abstract class t37 extends LockFreeLinkedListNode implements aj4, jv6 {
    public i47 a;

    @Override // defpackage.jv6
    public final ok9 b() {
        return null;
    }

    public abstract boolean c();

    public abstract void d(Throwable th);

    @Override // defpackage.aj4
    public final void dispose() {
        i47 i47Var = this.a;
        if (i47Var == null) {
            i47Var = null;
        }
        i47Var.removeNode$kotlinx_coroutines_core(this);
    }

    @Override // defpackage.jv6
    public final boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('@');
        sb.append(a24.F(this));
        sb.append("[job@");
        i47 i47Var = this.a;
        if (i47Var == null) {
            i47Var = null;
        }
        sb.append(a24.F(i47Var));
        sb.append(']');
        return sb.toString();
    }
}
