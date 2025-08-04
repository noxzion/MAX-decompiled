package defpackage;

import android.graphics.Bitmap;
import android.util.SparseIntArray;
import androidx.work.WorkRequest;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import one.me.rlottie.RLottie;

/* loaded from: classes2.dex */
public final /* synthetic */ class ie implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ ie(ArrayList arrayList, int i) {
        this.a = i;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        gi4 gi4Var;
        switch (this.a) {
            case 0:
                ((ScheduledExecutorService) ((r7e) ez3.e.f.b).getValue()).schedule(new ie(this.b, 1), 36L, TimeUnit.MILLISECONDS);
                break;
            case 1:
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.b;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        Bitmap bitmap = (Bitmap) ((WeakReference) arrayList.get(i)).get();
                        ((WeakReference) arrayList.get(i)).clear();
                        if (bitmap != null && !bitmap.isRecycled()) {
                            try {
                                bitmap.recycle();
                            } catch (Throwable th) {
                                RLottie.getLogger().o(th);
                            }
                        }
                        i++;
                    }
                }
                break;
            case 2:
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    ((Bitmap) it.next()).recycle();
                }
                break;
            case 3:
                ki4 ki4Var = ki4.k;
                ki4Var.getClass();
                int i2 = 0;
                while (true) {
                    ArrayList arrayList2 = this.b;
                    if (i2 >= arrayList2.size()) {
                        arrayList2.clear();
                        je.d(new ie(arrayList2, 4));
                        break;
                    } else {
                        Runnable runnable = (Runnable) arrayList2.get(i2);
                        if (runnable != null) {
                            ArrayList arrayList3 = ki4Var.c;
                            boolean zIsEmpty = arrayList3.isEmpty();
                            ArrayList arrayList4 = ki4Var.a;
                            if (!zIsEmpty && (ki4Var.g / 2 <= arrayList3.size() || (arrayList4.isEmpty() && ki4Var.e >= ki4Var.d))) {
                                gi4Var = (gi4) arrayList3.remove(0);
                            } else if (arrayList4.isEmpty()) {
                                gi4Var = new gi4("rlottie-bg-pool" + ki4Var.f + "-" + ji4.j.nextInt());
                                gi4Var.setPriority(10);
                                ki4Var.e = ki4Var.e + 1;
                            } else {
                                gi4Var = (gi4) arrayList4.remove(0);
                            }
                            if (!ki4Var.h) {
                                ((ScheduledExecutorService) ((r7e) ez3.e.f.b).getValue()).schedule(ki4Var.i, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, TimeUnit.MILLISECONDS);
                                ki4Var.h = true;
                            }
                            ki4Var.g++;
                            arrayList3.add(gi4Var);
                            SparseIntArray sparseIntArray = ki4Var.b;
                            sparseIntArray.put(gi4Var.o, sparseIntArray.get(gi4Var.o, 0) + 1);
                            if (gi4Var.getPriority() != 10) {
                                gi4Var.setPriority(10);
                            }
                            gi4Var.b(new g5(ki4Var, runnable, gi4Var, 21));
                        }
                        i2++;
                    }
                }
                break;
            default:
                ki4.l.add(this.b);
                break;
        }
    }
}
