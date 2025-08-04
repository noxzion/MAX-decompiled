package defpackage;

import android.util.SparseIntArray;
import androidx.work.WorkRequest;
import java.security.SecureRandom;
import java.util.LinkedList;
import java.util.Locale;
import java.util.NoSuchElementException;
import one.me.rlottie.RLottie;

/* loaded from: classes2.dex */
public final class ji4 {
    public static final SecureRandom j = new SecureRandom();
    public int e;
    public int g;
    public boolean h;
    public final LinkedList a = new LinkedList();
    public final SparseIntArray b = new SparseIntArray();
    public final LinkedList c = new LinkedList();
    public final re i = new re(16, this);
    public final int d = 4;
    public final int f = j.nextInt();

    public final gi4 a() {
        gi4 gi4Var = new gi4("rlottie-pool-" + this.f + "-" + j.nextInt());
        gi4Var.setPriority(10);
        return gi4Var;
    }

    public final void b(Runnable runnable) throws InterruptedException {
        gi4 gi4VarA;
        LinkedList linkedList = this.c;
        boolean zIsEmpty = linkedList.isEmpty();
        LinkedList linkedList2 = this.a;
        int i = this.d;
        if (!zIsEmpty && (this.g / 2 <= linkedList.size() || (linkedList2.isEmpty() && this.e >= i))) {
            try {
                gi4VarA = (gi4) linkedList.removeFirst();
            } catch (NoSuchElementException e) {
                RLottie.getLogger().o(e);
                gi4VarA = null;
            }
        } else if (linkedList2.isEmpty()) {
            gi4VarA = a();
            this.e++;
        } else {
            gi4VarA = (gi4) linkedList2.removeFirst();
        }
        if (!this.h) {
            je.e(this.i, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
            this.h = true;
        }
        if (gi4VarA == null) {
            gg9 logger = RLottie.getLogger();
            Locale locale = Locale.US;
            int size = linkedList.size();
            int i2 = this.g;
            int size2 = linkedList2.size();
            int i3 = this.e;
            StringBuilder sbI = rf0.i("DispatchQueuePool: queue is null – busyQueues.size=", size, ", totalTasksCount=", i2, ", queues.size=");
            th2.l(sbI, size2, ", createdCount=", i3, ", maxCount=");
            sbI.append(i);
            logger.j(sbI.toString(), new IllegalStateException("queue is null"));
            gi4VarA = a();
            this.e++;
        }
        this.g++;
        linkedList.add(gi4VarA);
        SparseIntArray sparseIntArray = this.b;
        int i4 = gi4VarA.o;
        sparseIntArray.put(i4, sparseIntArray.get(i4, 0) + 1);
        if (gi4VarA.getPriority() != 10) {
            gi4VarA.setPriority(10);
        }
        gi4VarA.b(new g5(this, runnable, gi4VarA, 20));
    }
}
