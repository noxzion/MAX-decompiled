package defpackage;

import android.net.Uri;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantLock;
import javax.inject.Provider;
import ru.ok.android.api.core.ApiInvocationException;
import ru.ok.android.api.core.ApiScopeException;

/* loaded from: classes2.dex */
public final class te4 implements uk {
    public final /* synthetic */ int a;
    public final vk b;
    public final t55 c;
    public final Provider d;
    public volatile boolean e;
    public final Object f;
    public final Object g;

    public te4(ql6 ql6Var, ew ewVar, rl rlVar, Provider provider) {
        this.a = 1;
        this.b = ql6Var;
        this.c = ewVar;
        this.f = rlVar;
        this.d = provider;
        this.g = new ReentrantLock();
    }

    @Override // defpackage.uk
    public final Object a(yk ykVar) throws ApiInvocationException {
        switch (this.a) {
            case 0:
                ppc ppcVarF = this.c.f();
                String str = ppcVarF.a.d;
                try {
                    if (this.e || str == null) {
                        synchronized (this.g) {
                            if (this.e || str == null) {
                                c(ppcVarF, str);
                            }
                        }
                    }
                    return ((ql6) this.b).a(ykVar, this.c.f().a);
                } catch (ApiInvocationException e) {
                    if (ykVar.getScopeAfter() != ll.a || !xy6.u(e)) {
                        throw e;
                    }
                    t55 t55Var = this.c;
                    ppc ppcVarF2 = t55Var.f();
                    c(ppcVarF2, ppcVarF2.a.d);
                    return ((ql6) this.b).a(ykVar, t55Var.f().a);
                } catch (ApiScopeException unused) {
                    t55 t55Var2 = this.c;
                    ppc ppcVarF3 = t55Var2.f();
                    c(ppcVarF3, ppcVarF3.a.d);
                    return ((ql6) this.b).a(ykVar, t55Var2.f().a);
                }
            default:
                ppc ppcVarF4 = this.c.f();
                String str2 = ppcVarF4.a.d;
                try {
                    ReentrantLock reentrantLock = (ReentrantLock) this.g;
                    reentrantLock.lock();
                    try {
                        if (this.e || str2 == null) {
                            b(ppcVarF4, str2);
                        }
                        reentrantLock.unlock();
                        return ((ql6) this.b).a(ykVar, this.c.f().a);
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                } catch (ApiInvocationException e2) {
                    if (ykVar.getScopeAfter() != ll.a || !xy6.u(e2)) {
                        throw e2;
                    }
                    t55 t55Var3 = this.c;
                    ppc ppcVarF5 = t55Var3.f();
                    b(ppcVarF5, ppcVarF5.a.d);
                    return ((ql6) this.b).a(ykVar, t55Var3.f().a);
                } catch (ApiScopeException unused2) {
                    t55 t55Var4 = this.c;
                    ppc ppcVarF6 = t55Var4.f();
                    b(ppcVarF6, ppcVarF6.a.d);
                    return ((ql6) this.b).a(ykVar, t55Var4.f().a);
                }
        }
    }

    public void b(ppc ppcVar, String str) {
        ReentrantLock reentrantLock = (ReentrantLock) this.g;
        reentrantLock.lock();
        try {
            if (hhd.f(str, this.c.f().a.d) || this.e) {
                ql qlVarN = ((rl) this.f).n();
                ppc ppcVarD = ppcVar.d(Uri.parse(qlVarN.b));
                this.c.g(ppcVarD);
                d(ppcVarD, qlVarN.a);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public void c(ppc ppcVar, String str) {
        synchronized (this.g) {
            try {
                if (Objects.equals(str, this.c.f().a.d)) {
                    w4g w4gVar = new w4g(new i70(((mle) this.f).c(), (String) this.d.get()), dp7.g);
                    dp7 dp7Var = (dp7) ((ql6) this.b).a(w4gVar, ppcVar.a);
                    this.c.g(ppcVar.c(dp7Var.b, dp7Var.c));
                    this.e = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(ppc ppcVar, String str) {
        ReentrantLock reentrantLock = (ReentrantLock) this.g;
        reentrantLock.lock();
        try {
            w4g w4gVar = new w4g(new i70(str, (String) this.d.get()), dp7.g);
            dp7 dp7Var = (dp7) ((ql6) this.b).a(w4gVar, ppcVar.a);
            this.c.g(ppcVar.c(dp7Var.b, dp7Var.c));
            this.e = false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public te4(ql6 ql6Var, fq3 fq3Var, mle mleVar, Provider provider) {
        this.a = 0;
        this.g = new Object();
        this.e = false;
        this.b = ql6Var;
        this.c = fq3Var;
        this.f = mleVar;
        this.d = provider;
    }
}
