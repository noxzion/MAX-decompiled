package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;

/* loaded from: classes2.dex */
public final class c5 {
    public static final /* synthetic */ int c = 0;
    public final a5 a;
    public final r7e b;

    public c5(Context context, a5 a5Var) {
        this.a = a5Var;
        this.b = new r7e(new b5(context, 0));
    }

    public final Account a() {
        Object kccVar;
        try {
            kccVar = (Account) cs.Z(0, ((AccountManager) this.b.getValue()).getAccountsByType(this.a.a));
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (kccVar instanceof kcc) {
            kccVar = null;
        }
        return (Account) kccVar;
    }

    public final void b() {
        udd.q("c5", "removeAccount start");
        Account accountA = a();
        if (accountA != null) {
            try {
                ((AccountManager) this.b.getValue()).removeAccountExplicitly(accountA);
            } catch (Throwable th) {
                udd.s("c5", "removeAccountExplicitly failed!", th);
            }
        }
        udd.q("c5", "removeAccount finished!");
    }
}
