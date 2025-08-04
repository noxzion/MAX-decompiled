package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public class i47 implements g37, yw2, hja {
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _state$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(i47.class, Object.class, "_state$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater _parentHandle$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(i47.class, Object.class, "_parentHandle$volatile");

    public i47(boolean z) {
        this._state$volatile = z ? j47.g : j47.f;
    }

    public static String E(Object obj) {
        if (!(obj instanceof c47)) {
            return obj instanceof jv6 ? ((jv6) obj).isActive() ? "Active" : "New" : obj instanceof r73 ? "Cancelled" : "Completed";
        }
        c47 c47Var = (c47) obj;
        return c47Var.d() ? "Cancelling" : c47.b.get(c47Var) != 0 ? "Completing" : "Active";
    }

    public static final void access$continueCompleting(i47 i47Var, c47 c47Var, ww2 ww2Var, Object obj) {
        i47Var.getClass();
        ww2 ww2VarZ = z(ww2Var);
        if (ww2VarZ == null || !i47Var.G(c47Var, ww2VarZ, obj)) {
            c47Var.a.close(2);
            ww2 ww2VarZ2 = z(ww2Var);
            if (ww2VarZ2 == null || !i47Var.G(c47Var, ww2VarZ2, obj)) {
                i47Var.afterCompletion(i47Var.v(c47Var, obj));
            }
        }
    }

    public static final Object access$onAwaitInternalProcessResFunc(i47 i47Var, Object obj, Object obj2) throws Throwable {
        i47Var.getClass();
        if (obj2 instanceof r73) {
            throw ((r73) obj2).a;
        }
        return obj2;
    }

    public static final void access$onAwaitInternalRegFunc(i47 i47Var, zvc zvcVar, Object obj) {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = i47Var.getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof jv6)) {
                if (!(state$kotlinx_coroutines_core instanceof r73)) {
                    state$kotlinx_coroutines_core = j47.a(state$kotlinx_coroutines_core);
                }
                ((yvc) zvcVar).X = state$kotlinx_coroutines_core;
                return;
            }
        } while (i47Var.D(state$kotlinx_coroutines_core) < 0);
        ((yvc) zvcVar).c = lp.t(i47Var, true, new d47(i47Var, zvcVar, 0));
    }

    public static final void access$registerSelectForOnJoin(i47 i47Var, zvc zvcVar, Object obj) {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = i47Var.getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof jv6)) {
                ((yvc) zvcVar).X = jue.a;
                return;
            }
        } while (i47Var.D(state$kotlinx_coroutines_core) < 0);
        ((yvc) zvcVar).c = lp.t(i47Var, true, new d47(i47Var, zvcVar, 1));
    }

    public static /* synthetic */ JobCancellationException defaultCancellationException$kotlinx_coroutines_core$default(i47 i47Var, String str, Throwable th, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: defaultCancellationException");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            th = null;
        }
        if (str == null) {
            str = i47Var.cancellationExceptionMessage();
        }
        return new JobCancellationException(str, th, i47Var);
    }

    public static /* synthetic */ void getOnAwaitInternal$annotations() {
    }

    public static /* synthetic */ void getOnJoin$annotations() {
    }

    public static /* synthetic */ CancellationException toCancellationException$default(i47 i47Var, Throwable th, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return i47Var.toCancellationException(th, str);
    }

    public static ww2 z(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.isRemoved()) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.getPrevNode();
        }
        while (true) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.getNextNode();
            if (!lockFreeLinkedListNode.isRemoved()) {
                if (lockFreeLinkedListNode instanceof ww2) {
                    return (ww2) lockFreeLinkedListNode;
                }
                if (lockFreeLinkedListNode instanceof ok9) {
                    return null;
                }
            }
        }
    }

    public final void A(ok9 ok9Var, Throwable th) throws Throwable {
        onCancelling(th);
        ok9Var.close(4);
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode nextNode = (LockFreeLinkedListNode) ok9Var.getNext(); !hhd.f(nextNode, ok9Var); nextNode = nextNode.getNextNode()) {
            if ((nextNode instanceof t37) && ((t37) nextNode).c()) {
                try {
                    ((t37) nextNode).d(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        jjd.d(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + nextNode + " for " + this, th2);
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            handleOnCompletionException$kotlinx_coroutines_core(completionHandlerException);
        }
        s(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [cv6] */
    public final void B(yv4 yv4Var) {
        ok9 ok9Var = new ok9();
        if (!yv4Var.a) {
            ok9Var = new cv6(ok9Var);
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, yv4Var, ok9Var) && atomicReferenceFieldUpdater.get(this) == yv4Var) {
        }
    }

    public final void C(t37 t37Var) {
        t37Var.addOneIfEmpty(new ok9());
        LockFreeLinkedListNode nextNode = t37Var.getNextNode();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, t37Var, nextNode) && atomicReferenceFieldUpdater.get(this) == t37Var) {
        }
    }

    public final int D(Object obj) {
        if (obj instanceof yv4) {
            if (((yv4) obj).a) {
                return 0;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
            yv4 yv4Var = j47.g;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, yv4Var)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            onStart();
            return 1;
        }
        if (!(obj instanceof cv6)) {
            return 0;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _state$volatile$FU;
        ok9 ok9Var = ((cv6) obj).a;
        while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, ok9Var)) {
            if (atomicReferenceFieldUpdater2.get(this) != obj) {
                return -1;
            }
        }
        onStart();
        return 1;
    }

    public final Object F(Object obj, Object obj2) throws Throwable {
        if (!(obj instanceof jv6)) {
            return j47.a;
        }
        if (((obj instanceof yv4) || (obj instanceof t37)) && !(obj instanceof ww2) && !(obj2 instanceof r73)) {
            jv6 jv6Var = (jv6) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
            Symbol symbol = j47.a;
            Object kv6Var = obj2 instanceof jv6 ? new kv6((jv6) obj2) : obj2;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, jv6Var, kv6Var)) {
                if (atomicReferenceFieldUpdater.get(this) != jv6Var) {
                    return j47.c;
                }
            }
            onCancelling(null);
            onCompletionInternal(obj2);
            t(jv6Var, obj2);
            return obj2;
        }
        jv6 jv6Var2 = (jv6) obj;
        ok9 ok9VarX = x(jv6Var2);
        if (ok9VarX == null) {
            return j47.c;
        }
        c47 c47Var = jv6Var2 instanceof c47 ? (c47) jv6Var2 : null;
        if (c47Var == null) {
            c47Var = new c47(ok9VarX, null);
        }
        synchronized (c47Var) {
            try {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = c47.b;
                if (atomicIntegerFieldUpdater.get(c47Var) != 0) {
                    return j47.a;
                }
                atomicIntegerFieldUpdater.set(c47Var, 1);
                if (c47Var != jv6Var2) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _state$volatile$FU;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, jv6Var2, c47Var)) {
                        if (atomicReferenceFieldUpdater2.get(this) != jv6Var2) {
                            return j47.c;
                        }
                    }
                }
                boolean zD = c47Var.d();
                r73 r73Var = obj2 instanceof r73 ? (r73) obj2 : null;
                if (r73Var != null) {
                    c47Var.a(r73Var.a);
                }
                Throwable thC = zD ^ true ? c47Var.c() : null;
                if (thC != null) {
                    A(ok9VarX, thC);
                }
                ww2 ww2VarZ = z(ok9VarX);
                if (ww2VarZ != null && G(c47Var, ww2VarZ, obj2)) {
                    return j47.b;
                }
                ok9VarX.close(2);
                ww2 ww2VarZ2 = z(ok9VarX);
                return (ww2VarZ2 == null || !G(c47Var, ww2VarZ2, obj2)) ? v(c47Var, obj2) : j47.b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean G(c47 c47Var, ww2 ww2Var, Object obj) {
        while (lp.t(ww2Var.b, false, new b47(this, c47Var, ww2Var, obj)) == zk9.a) {
            ww2Var = z(ww2Var);
            if (ww2Var == null) {
                return false;
            }
        }
        return true;
    }

    public Object a(Continuation continuation) {
        return awaitInternal(continuation);
    }

    public void afterCompletion(Object obj) {
    }

    public void afterResume(Object obj) {
        afterCompletion(obj);
    }

    @Override // defpackage.g37
    public final vw2 attachChild(yw2 yw2Var) {
        ww2 ww2Var = new ww2(yw2Var);
        ww2Var.a = this;
        loop0: while (true) {
            Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (state$kotlinx_coroutines_core instanceof yv4) {
                yv4 yv4Var = (yv4) state$kotlinx_coroutines_core;
                if (yv4Var.a) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, state$kotlinx_coroutines_core, ww2Var)) {
                        if (atomicReferenceFieldUpdater.get(this) != state$kotlinx_coroutines_core) {
                            break;
                        }
                    }
                    break loop0;
                }
                B(yv4Var);
            } else {
                boolean z = state$kotlinx_coroutines_core instanceof jv6;
                zk9 zk9Var = zk9.a;
                if (!z) {
                    Object state$kotlinx_coroutines_core2 = getState$kotlinx_coroutines_core();
                    r73 r73Var = state$kotlinx_coroutines_core2 instanceof r73 ? (r73) state$kotlinx_coroutines_core2 : null;
                    ww2Var.d(r73Var != null ? r73Var.a : null);
                    return zk9Var;
                }
                ok9 ok9VarB = ((jv6) state$kotlinx_coroutines_core).b();
                if (ok9VarB == null) {
                    C((t37) state$kotlinx_coroutines_core);
                } else if (!ok9VarB.addLast(ww2Var, 7)) {
                    boolean zAddLast = ok9VarB.addLast(ww2Var, 3);
                    Object state$kotlinx_coroutines_core3 = getState$kotlinx_coroutines_core();
                    if (state$kotlinx_coroutines_core3 instanceof c47) {
                        thC = ((c47) state$kotlinx_coroutines_core3).c();
                    } else {
                        r73 r73Var2 = state$kotlinx_coroutines_core3 instanceof r73 ? (r73) state$kotlinx_coroutines_core3 : null;
                        if (r73Var2 != null) {
                            thC = r73Var2.a;
                        }
                    }
                    ww2Var.d(thC);
                    if (zAddLast) {
                        break loop0;
                    }
                    return zk9Var;
                }
            }
        }
        return ww2Var;
    }

    public final Object awaitInternal(Continuation<Object> continuation) throws Throwable {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof jv6)) {
                if (state$kotlinx_coroutines_core instanceof r73) {
                    throw ((r73) state$kotlinx_coroutines_core).a;
                }
                return j47.a(state$kotlinx_coroutines_core);
            }
        } while (D(state$kotlinx_coroutines_core) < 0);
        return r(continuation);
    }

    public /* synthetic */ void cancel() {
        cancel((CancellationException) null);
    }

    public final boolean cancelCoroutine(Throwable th) {
        return cancelImpl$kotlinx_coroutines_core(th);
    }

    public final boolean cancelImpl$kotlinx_coroutines_core(Object obj) throws Throwable {
        Symbol symbol;
        Object objF = j47.a;
        if (getOnCancelComplete$kotlinx_coroutines_core()) {
            do {
                Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
                if (state$kotlinx_coroutines_core instanceof jv6) {
                    if (state$kotlinx_coroutines_core instanceof c47) {
                        c47 c47Var = (c47) state$kotlinx_coroutines_core;
                        c47Var.getClass();
                        if (c47.b.get(c47Var) != 0) {
                        }
                    }
                    objF = F(state$kotlinx_coroutines_core, new r73(u(obj), false));
                }
                objF = j47.a;
                break;
            } while (objF == j47.c);
            if (objF == j47.b) {
                return true;
            }
        }
        if (objF == j47.a) {
            Throwable thU = null;
            loop1: while (true) {
                Object state$kotlinx_coroutines_core2 = getState$kotlinx_coroutines_core();
                if (!(state$kotlinx_coroutines_core2 instanceof c47)) {
                    if (!(state$kotlinx_coroutines_core2 instanceof jv6)) {
                        symbol = j47.d;
                        break;
                    }
                    if (thU == null) {
                        thU = u(obj);
                    }
                    jv6 jv6Var = (jv6) state$kotlinx_coroutines_core2;
                    if (jv6Var.isActive()) {
                        ok9 ok9VarX = x(jv6Var);
                        if (ok9VarX != null) {
                            c47 c47Var2 = new c47(ok9VarX, thU);
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, jv6Var, c47Var2)) {
                                if (atomicReferenceFieldUpdater.get(this) != jv6Var) {
                                    break;
                                }
                            }
                            A(ok9VarX, thU);
                            symbol = j47.a;
                            break loop1;
                        }
                        continue;
                    } else {
                        Object objF2 = F(state$kotlinx_coroutines_core2, new r73(thU, false));
                        if (objF2 == j47.a) {
                            throw new IllegalStateException(("Cannot happen in " + state$kotlinx_coroutines_core2).toString());
                        }
                        if (objF2 != j47.c) {
                            objF = objF2;
                            break;
                        }
                    }
                } else {
                    synchronized (state$kotlinx_coroutines_core2) {
                        try {
                            c47 c47Var3 = (c47) state$kotlinx_coroutines_core2;
                            c47Var3.getClass();
                            if (c47.o.get(c47Var3) == j47.e) {
                                symbol = j47.d;
                            } else {
                                boolean zD = ((c47) state$kotlinx_coroutines_core2).d();
                                if (obj != null || !zD) {
                                    if (thU == null) {
                                        thU = u(obj);
                                    }
                                    ((c47) state$kotlinx_coroutines_core2).a(thU);
                                }
                                Throwable thC = zD ^ true ? ((c47) state$kotlinx_coroutines_core2).c() : null;
                                if (thC != null) {
                                    A(((c47) state$kotlinx_coroutines_core2).a, thC);
                                }
                                symbol = j47.a;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            objF = symbol;
        }
        if (objF == j47.a || objF == j47.b) {
            return true;
        }
        if (objF == j47.d) {
            return false;
        }
        afterCompletion(objF);
        return true;
    }

    public void cancelInternal(Throwable th) throws Throwable {
        cancelImpl$kotlinx_coroutines_core(th);
    }

    public String cancellationExceptionMessage() {
        return "Job was cancelled";
    }

    public boolean childCancelled(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return cancelImpl$kotlinx_coroutines_core(th) && getHandlesException$kotlinx_coroutines_core();
    }

    public final JobCancellationException defaultCancellationException$kotlinx_coroutines_core(String str, Throwable th) {
        if (str == null) {
            str = cancellationExceptionMessage();
        }
        return new JobCancellationException(str, th, this);
    }

    @Override // defpackage.hu3
    public <R> R fold(R r, i26 i26Var) {
        return (R) i26Var.invoke(r, this);
    }

    @Override // defpackage.hu3
    public <E extends fu3> E get(gu3 gu3Var) {
        return (E) urd.r(this, gu3Var);
    }

    @Override // defpackage.g37
    public final CancellationException getCancellationException() {
        CancellationException cancellationException;
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (!(state$kotlinx_coroutines_core instanceof c47)) {
            if (!(state$kotlinx_coroutines_core instanceof jv6)) {
                return state$kotlinx_coroutines_core instanceof r73 ? toCancellationException$default(this, ((r73) state$kotlinx_coroutines_core).a, null, 1, null) : new JobCancellationException(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        Throwable thC = ((c47) state$kotlinx_coroutines_core).c();
        if (thC != null && (cancellationException = toCancellationException(thC, getClass().getSimpleName().concat(" is cancelling"))) != null) {
            return cancellationException;
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    @Override // defpackage.hja
    public CancellationException getChildJobCancellationCause() {
        CancellationException cancellationExceptionC;
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof c47) {
            cancellationExceptionC = ((c47) state$kotlinx_coroutines_core).c();
        } else if (state$kotlinx_coroutines_core instanceof r73) {
            cancellationExceptionC = ((r73) state$kotlinx_coroutines_core).a;
        } else {
            if (state$kotlinx_coroutines_core instanceof jv6) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + state$kotlinx_coroutines_core).toString());
            }
            cancellationExceptionC = null;
        }
        CancellationException cancellationException = cancellationExceptionC instanceof CancellationException ? cancellationExceptionC : null;
        return cancellationException == null ? new JobCancellationException("Parent job is ".concat(E(state$kotlinx_coroutines_core)), cancellationExceptionC, this) : cancellationException;
    }

    @Override // defpackage.g37
    public final dyc getChildren() {
        return new es(6, new e47(this, null));
    }

    public final Object getCompletedInternal$kotlinx_coroutines_core() throws Throwable {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (!(!(state$kotlinx_coroutines_core instanceof jv6))) {
            throw new IllegalStateException("This job has not completed yet".toString());
        }
        if (state$kotlinx_coroutines_core instanceof r73) {
            throw ((r73) state$kotlinx_coroutines_core).a;
        }
        return j47.a(state$kotlinx_coroutines_core);
    }

    public final Throwable getCompletionCause() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof c47) {
            Throwable thC = ((c47) state$kotlinx_coroutines_core).c();
            if (thC != null) {
                return thC;
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (state$kotlinx_coroutines_core instanceof jv6) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (state$kotlinx_coroutines_core instanceof r73) {
            return ((r73) state$kotlinx_coroutines_core).a;
        }
        return null;
    }

    public final boolean getCompletionCauseHandled() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof r73) {
            r73 r73Var = (r73) state$kotlinx_coroutines_core;
            r73Var.getClass();
            if (r73.b.get(r73Var) != 0) {
                return true;
            }
        }
        return false;
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (!(!(state$kotlinx_coroutines_core instanceof jv6))) {
            throw new IllegalStateException("This job has not completed yet".toString());
        }
        r73 r73Var = state$kotlinx_coroutines_core instanceof r73 ? (r73) state$kotlinx_coroutines_core : null;
        if (r73Var != null) {
            return r73Var.a;
        }
        return null;
    }

    public boolean getHandlesException$kotlinx_coroutines_core() {
        return true;
    }

    @Override // defpackage.fu3
    public final gu3 getKey() {
        return xhd.c;
    }

    public final vvc getOnAwaitInternal() {
        f47 f47Var = f47.a;
        ete.g(3, f47Var);
        g47 g47Var = g47.a;
        ete.g(3, g47Var);
        return new b0d(this, f47Var, g47Var, null, 13);
    }

    public boolean getOnCancelComplete$kotlinx_coroutines_core() {
        return false;
    }

    public final uvc getOnJoin() {
        h47 h47Var = h47.a;
        ete.g(3, h47Var);
        nxc nxcVar = new nxc();
        nxcVar.a = this;
        nxcVar.b = h47Var;
        nxcVar.c = null;
        Symbol symbol = bwc.a;
        nxcVar.o = awc.a;
        return nxcVar;
    }

    public g37 getParent() {
        vw2 parentHandle$kotlinx_coroutines_core = getParentHandle$kotlinx_coroutines_core();
        if (parentHandle$kotlinx_coroutines_core != null) {
            return parentHandle$kotlinx_coroutines_core.getParent();
        }
        return null;
    }

    public final vw2 getParentHandle$kotlinx_coroutines_core() {
        return (vw2) _parentHandle$volatile$FU.get(this);
    }

    public final Object getState$kotlinx_coroutines_core() {
        return _state$volatile$FU.get(this);
    }

    public boolean handleJobException(Throwable th) {
        return false;
    }

    public void handleOnCompletionException$kotlinx_coroutines_core(Throwable th) throws Throwable {
        throw th;
    }

    public final void initParentJob(g37 g37Var) {
        zk9 zk9Var = zk9.a;
        if (g37Var == null) {
            setParentHandle$kotlinx_coroutines_core(zk9Var);
            return;
        }
        g37Var.start();
        vw2 vw2VarAttachChild = g37Var.attachChild(this);
        setParentHandle$kotlinx_coroutines_core(vw2VarAttachChild);
        if (isCompleted()) {
            vw2VarAttachChild.dispose();
            setParentHandle$kotlinx_coroutines_core(zk9Var);
        }
    }

    @Override // defpackage.g37
    public final aj4 invokeOnCompletion(u16 u16Var) {
        return invokeOnCompletionInternal$kotlinx_coroutines_core(true, new ej4(1, u16Var));
    }

    public final aj4 invokeOnCompletionInternal$kotlinx_coroutines_core(boolean z, t37 t37Var) {
        zk9 zk9Var;
        boolean z2;
        boolean zAddLast;
        t37Var.a = this;
        loop0: while (true) {
            Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            boolean z3 = state$kotlinx_coroutines_core instanceof yv4;
            zk9Var = zk9.a;
            z2 = true;
            if (!z3) {
                if (!(state$kotlinx_coroutines_core instanceof jv6)) {
                    z2 = false;
                    break;
                }
                jv6 jv6Var = (jv6) state$kotlinx_coroutines_core;
                ok9 ok9VarB = jv6Var.b();
                if (ok9VarB == null) {
                    C((t37) state$kotlinx_coroutines_core);
                } else {
                    if (t37Var.c()) {
                        c47 c47Var = jv6Var instanceof c47 ? (c47) jv6Var : null;
                        Throwable thC = c47Var != null ? c47Var.c() : null;
                        if (thC != null) {
                            if (z) {
                                t37Var.d(thC);
                            }
                            return zk9Var;
                        }
                        zAddLast = ok9VarB.addLast(t37Var, 5);
                    } else {
                        zAddLast = ok9VarB.addLast(t37Var, 1);
                    }
                    if (zAddLast) {
                        break;
                    }
                }
            } else {
                yv4 yv4Var = (yv4) state$kotlinx_coroutines_core;
                if (yv4Var.a) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, state$kotlinx_coroutines_core, t37Var)) {
                        if (atomicReferenceFieldUpdater.get(this) != state$kotlinx_coroutines_core) {
                            break;
                        }
                    }
                    break loop0;
                }
                B(yv4Var);
            }
        }
        if (z2) {
            return t37Var;
        }
        if (z) {
            Object state$kotlinx_coroutines_core2 = getState$kotlinx_coroutines_core();
            r73 r73Var = state$kotlinx_coroutines_core2 instanceof r73 ? (r73) state$kotlinx_coroutines_core2 : null;
            t37Var.d(r73Var != null ? r73Var.a : null);
        }
        return zk9Var;
    }

    @Override // defpackage.g37
    public boolean isActive() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        return (state$kotlinx_coroutines_core instanceof jv6) && ((jv6) state$kotlinx_coroutines_core).isActive();
    }

    @Override // defpackage.g37
    public final boolean isCancelled() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        return (state$kotlinx_coroutines_core instanceof r73) || ((state$kotlinx_coroutines_core instanceof c47) && ((c47) state$kotlinx_coroutines_core).d());
    }

    @Override // defpackage.g37
    public final boolean isCompleted() {
        return !(getState$kotlinx_coroutines_core() instanceof jv6);
    }

    public final boolean isCompletedExceptionally() {
        return getState$kotlinx_coroutines_core() instanceof r73;
    }

    public boolean isScopedCoroutine() {
        return this instanceof fo0;
    }

    @Override // defpackage.g37
    public final Object join(Continuation<? super jue> continuation) {
        boolean z;
        while (true) {
            Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof jv6)) {
                z = false;
                break;
            }
            if (D(state$kotlinx_coroutines_core) >= 0) {
                z = true;
                break;
            }
        }
        jue jueVar = jue.a;
        if (z) {
            Object objY = y(continuation);
            return objY == pu3.a ? objY : jueVar;
        }
        lp.m(continuation.getContext());
        return jueVar;
    }

    public Object m() {
        return getCompletedInternal$kotlinx_coroutines_core();
    }

    public final boolean makeCompleting$kotlinx_coroutines_core(Object obj) {
        Object objF;
        do {
            objF = F(getState$kotlinx_coroutines_core(), obj);
            if (objF == j47.a) {
                return false;
            }
            if (objF == j47.b) {
                return true;
            }
        } while (objF == j47.c);
        afterCompletion(objF);
        return true;
    }

    public final Object makeCompletingOnce$kotlinx_coroutines_core(Object obj) {
        Object objF;
        do {
            objF = F(getState$kotlinx_coroutines_core(), obj);
            if (objF == j47.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                r73 r73Var = obj instanceof r73 ? (r73) obj : null;
                throw new IllegalStateException(str, r73Var != null ? r73Var.a : null);
            }
        } while (objF == j47.c);
        return objF;
    }

    @Override // defpackage.hu3
    public hu3 minusKey(gu3 gu3Var) {
        return urd.z(this, gu3Var);
    }

    public String nameString$kotlinx_coroutines_core() {
        return getClass().getSimpleName();
    }

    public void onCancelling(Throwable th) {
    }

    public void onCompletionInternal(Object obj) {
    }

    public void onStart() {
    }

    @Override // defpackage.yw2
    public final void parentCancelled(hja hjaVar) throws Throwable {
        cancelImpl$kotlinx_coroutines_core(hjaVar);
    }

    public g37 plus(g37 g37Var) {
        return g37Var;
    }

    public final Object r(Continuation continuation) {
        a47 a47Var = new a47(this, urd.y(continuation));
        a47Var.n();
        bm3.s(a47Var, new ov1(2, lp.t(this, true, new uw2(a47Var, 1))));
        return a47Var.m();
    }

    public final void removeNode$kotlinx_coroutines_core(t37 t37Var) {
        while (true) {
            Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof t37)) {
                if (!(state$kotlinx_coroutines_core instanceof jv6) || ((jv6) state$kotlinx_coroutines_core).b() == null) {
                    return;
                }
                t37Var.mo15remove();
                return;
            }
            if (state$kotlinx_coroutines_core != t37Var) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
            yv4 yv4Var = j47.g;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, state$kotlinx_coroutines_core, yv4Var)) {
                if (atomicReferenceFieldUpdater.get(this) != state$kotlinx_coroutines_core) {
                    break;
                }
            }
            return;
        }
    }

    public final boolean s(Throwable th) {
        if (isScopedCoroutine()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        vw2 parentHandle$kotlinx_coroutines_core = getParentHandle$kotlinx_coroutines_core();
        return (parentHandle$kotlinx_coroutines_core == null || parentHandle$kotlinx_coroutines_core == zk9.a) ? z : parentHandle$kotlinx_coroutines_core.a(th) || z;
    }

    public final void setParentHandle$kotlinx_coroutines_core(vw2 vw2Var) {
        _parentHandle$volatile$FU.set(this, vw2Var);
    }

    @Override // defpackage.g37
    public final boolean start() {
        int iD;
        do {
            iD = D(getState$kotlinx_coroutines_core());
            if (iD == 0) {
                return false;
            }
        } while (iD != 1);
        return true;
    }

    public final void t(jv6 jv6Var, Object obj) throws Throwable {
        vw2 parentHandle$kotlinx_coroutines_core = getParentHandle$kotlinx_coroutines_core();
        if (parentHandle$kotlinx_coroutines_core != null) {
            parentHandle$kotlinx_coroutines_core.dispose();
            setParentHandle$kotlinx_coroutines_core(zk9.a);
        }
        CompletionHandlerException completionHandlerException = null;
        r73 r73Var = obj instanceof r73 ? (r73) obj : null;
        Throwable th = r73Var != null ? r73Var.a : null;
        if (jv6Var instanceof t37) {
            try {
                ((t37) jv6Var).d(th);
                return;
            } catch (Throwable th2) {
                handleOnCompletionException$kotlinx_coroutines_core(new CompletionHandlerException("Exception in completion handler " + jv6Var + " for " + this, th2));
                return;
            }
        }
        ok9 ok9VarB = jv6Var.b();
        if (ok9VarB != null) {
            ok9VarB.close(1);
            for (LockFreeLinkedListNode nextNode = (LockFreeLinkedListNode) ok9VarB.getNext(); !hhd.f(nextNode, ok9VarB); nextNode = nextNode.getNextNode()) {
                if (nextNode instanceof t37) {
                    try {
                        ((t37) nextNode).d(th);
                    } catch (Throwable th3) {
                        if (completionHandlerException != null) {
                            jjd.d(completionHandlerException, th3);
                        } else {
                            completionHandlerException = new CompletionHandlerException("Exception in completion handler " + nextNode + " for " + this, th3);
                        }
                    }
                }
            }
            if (completionHandlerException != null) {
                handleOnCompletionException$kotlinx_coroutines_core(completionHandlerException);
            }
        }
    }

    public final CancellationException toCancellationException(Throwable th, String str) {
        CancellationException jobCancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (jobCancellationException == null) {
            if (str == null) {
                str = cancellationExceptionMessage();
            }
            jobCancellationException = new JobCancellationException(str, th, this);
        }
        return jobCancellationException;
    }

    public final String toDebugString() {
        return nameString$kotlinx_coroutines_core() + '{' + E(getState$kotlinx_coroutines_core()) + '}';
    }

    public String toString() {
        return toDebugString() + '@' + a24.F(this);
    }

    public final Throwable u(Object obj) {
        if (!(obj == null ? true : obj instanceof Throwable)) {
            return ((hja) obj).getChildJobCancellationCause();
        }
        Throwable th = (Throwable) obj;
        return th == null ? new JobCancellationException(cancellationExceptionMessage(), null, this) : th;
    }

    public final Object v(c47 c47Var, Object obj) throws Throwable {
        boolean zD;
        Throwable thW;
        r73 r73Var = obj instanceof r73 ? (r73) obj : null;
        Throwable th = r73Var != null ? r73Var.a : null;
        synchronized (c47Var) {
            zD = c47Var.d();
            ArrayList<Throwable> arrayListE = c47Var.e(th);
            thW = w(c47Var, arrayListE);
            if (thW != null && arrayListE.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListE.size()));
                for (Throwable th2 : arrayListE) {
                    if (th2 != thW && th2 != thW && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        jjd.d(thW, th2);
                    }
                }
            }
        }
        if (thW != null && thW != th) {
            obj = new r73(thW, false);
        }
        if (thW != null && (s(thW) || handleJobException(thW))) {
            r73 r73Var2 = (r73) obj;
            r73Var2.getClass();
            r73.b.compareAndSet(r73Var2, 0, 1);
        }
        if (!zD) {
            onCancelling(thW);
        }
        onCompletionInternal(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
        Object kv6Var = obj instanceof jv6 ? new kv6((jv6) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, c47Var, kv6Var) && atomicReferenceFieldUpdater.get(this) == c47Var) {
        }
        t(c47Var, obj);
        return obj;
    }

    public final Throwable w(c47 c47Var, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (c47Var.d()) {
                return new JobCancellationException(cancellationExceptionMessage(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                Throwable th3 = (Throwable) next2;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj = next2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public final ok9 x(jv6 jv6Var) {
        ok9 ok9VarB = jv6Var.b();
        if (ok9VarB != null) {
            return ok9VarB;
        }
        if (jv6Var instanceof yv4) {
            return new ok9();
        }
        if (jv6Var instanceof t37) {
            C((t37) jv6Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + jv6Var).toString());
    }

    public final Object y(Continuation continuation) {
        zv1 zv1Var = new zv1(1, urd.y(continuation));
        zv1Var.n();
        bm3.s(zv1Var, new ov1(2, lp.t(this, true, new ej4(2, zv1Var))));
        Object objM = zv1Var.m();
        return objM == pu3.a ? objM : jue.a;
    }

    public /* synthetic */ boolean cancel(Throwable th) throws Throwable {
        Throwable jobCancellationException;
        if (th == null || (jobCancellationException = toCancellationException$default(this, th, null, 1, null)) == null) {
            jobCancellationException = new JobCancellationException(cancellationExceptionMessage(), null, this);
        }
        cancelInternal(jobCancellationException);
        return true;
    }

    @Override // defpackage.hu3
    public hu3 plus(hu3 hu3Var) {
        return hhd.I(this, hu3Var);
    }

    @Override // defpackage.g37
    public final aj4 invokeOnCompletion(boolean z, boolean z2, u16 u16Var) {
        t37 ej4Var;
        if (z) {
            ej4Var = new y17(u16Var);
        } else {
            ej4Var = new ej4(1, u16Var);
        }
        return invokeOnCompletionInternal$kotlinx_coroutines_core(z2, ej4Var);
    }

    @Override // defpackage.g37, defpackage.n1c
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(cancellationExceptionMessage(), null, this);
        }
        cancelInternal(cancellationException);
    }
}
