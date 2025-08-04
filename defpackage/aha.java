package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: classes2.dex */
public final /* synthetic */ class aha implements j26, of3, bid {
    public final /* synthetic */ eha a;
    public final /* synthetic */ long b;

    public /* synthetic */ aha(eha ehaVar, long j) {
        this.a = ehaVar;
        this.b = j;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        eha ehaVar = this.a;
        ehaVar.getClass();
        udd.s("eha", "handleMediaTypingError", (Throwable) obj);
        long j = this.b;
        LinkedBlockingDeque linkedBlockingDeque = eha.c(j).a;
        if (!linkedBlockingDeque.isEmpty()) {
            try {
                linkedBlockingDeque.pop();
            } catch (NoSuchElementException unused) {
            }
        }
        if (linkedBlockingDeque.isEmpty()) {
            return;
        }
        ehaVar.e(j);
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        mv9 mv9Var;
        eha ehaVar = this.a;
        ehaVar.getClass();
        long j = this.b;
        if (j == 0) {
            mv9Var = dhd.g(0L);
        } else {
            udd.p("eha", "sendMediaTyping %d", Long.valueOf(j));
            mv9Var = new mv9(1, new aha(ehaVar, j));
        }
        return mv9Var.n();
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) {
        bha bhaVar;
        eha ehaVar = this.a;
        ehaVar.getClass();
        ConcurrentHashMap concurrentHashMap = eha.b;
        long j = this.b;
        cha chaVar = (cha) concurrentHashMap.get(Long.valueOf(j));
        if (chaVar == null || (bhaVar = (bha) chaVar.a.peek()) == null) {
            ihdVar.onError(new Throwable("No media typing to send"));
        } else {
            ehaVar.d(j, bhaVar.a);
            ihdVar.a(Long.valueOf(bhaVar.b));
        }
    }
}
