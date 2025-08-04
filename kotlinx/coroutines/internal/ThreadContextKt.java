package kotlinx.coroutines.internal;

import defpackage.fu3;
import defpackage.hu3;
import defpackage.i26;
import defpackage.vg0;
import defpackage.zhe;
import kotlin.Metadata;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\r\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"*\u0010\u0011\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"2\u0010\u0014\u001a \u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00130\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012\"&\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00150\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012¨\u0006\u0017"}, d2 = {"Lhu3;", "context", "", "threadContextElements", "(Lhu3;)Ljava/lang/Object;", "countOrElement", "updateThreadContext", "(Lhu3;Ljava/lang/Object;)Ljava/lang/Object;", "oldState", "Ljue;", "restoreThreadContext", "(Lhu3;Ljava/lang/Object;)V", "Lkotlinx/coroutines/internal/Symbol;", "NO_THREAD_ELEMENTS", "Lkotlinx/coroutines/internal/Symbol;", "Lkotlin/Function2;", "Lfu3;", "countAll", "Li26;", "Lzhe;", "findOne", "Lkotlinx/coroutines/internal/ThreadState;", "updateState", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class ThreadContextKt {
    public static final Symbol NO_THREAD_ELEMENTS = new Symbol("NO_THREAD_ELEMENTS");
    private static final i26 countAll = new vg0(28);
    private static final i26 findOne = new vg0(29);
    private static final i26 updateState = new a();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object countAll$lambda$0(Object obj, fu3 fu3Var) {
        if (!(fu3Var instanceof zhe)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? fu3Var : Integer.valueOf(iIntValue + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zhe findOne$lambda$1(zhe zheVar, fu3 fu3Var) {
        if (zheVar != null) {
            return zheVar;
        }
        if (fu3Var instanceof zhe) {
            return (zhe) fu3Var;
        }
        return null;
    }

    public static final void restoreThreadContext(hu3 hu3Var, Object obj) {
        if (obj == NO_THREAD_ELEMENTS) {
            return;
        }
        if (obj instanceof ThreadState) {
            ((ThreadState) obj).restore(hu3Var);
        } else {
            ((zhe) hu3Var.fold(null, findOne)).restoreThreadContext(hu3Var, obj);
        }
    }

    public static final Object threadContextElements(hu3 hu3Var) {
        return hu3Var.fold(0, countAll);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThreadState updateState$lambda$2(ThreadState threadState, fu3 fu3Var) {
        if (fu3Var instanceof zhe) {
            zhe zheVar = (zhe) fu3Var;
            threadState.append(zheVar, zheVar.updateThreadContext(threadState.context));
        }
        return threadState;
    }

    public static final Object updateThreadContext(hu3 hu3Var, Object obj) {
        if (obj == null) {
            obj = threadContextElements(hu3Var);
        }
        return obj == 0 ? NO_THREAD_ELEMENTS : obj instanceof Integer ? hu3Var.fold(new ThreadState(hu3Var, ((Number) obj).intValue()), updateState) : ((zhe) obj).updateThreadContext(hu3Var);
    }
}
