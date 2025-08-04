package defpackage;

import android.app.Notification;
import android.content.Intent;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.work.impl.foreground.SystemForegroundService;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class fo implements Runnable {
    public final /* synthetic */ int a;
    public final int b;
    public final Object c;
    public final Object o;

    public /* synthetic */ fo(Object obj, int i, Object obj2, int i2) {
        this.a = i2;
        this.o = obj;
        this.b = i;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sn1 sn1Var;
        ArrayList arrayList;
        int iDecrementAndGet;
        Object obj = this.c;
        int i = this.b;
        Object obj2 = this.o;
        switch (this.a) {
            case 0:
                ((TextView) obj).setTypeface((Typeface) obj2, i);
                return;
            case 1:
                int i2 = BottomSheetBehavior.f0;
                ((BottomSheetBehavior) obj2).N(i, (View) obj, false);
                return;
            case 2:
                ArrayList arrayList2 = (ArrayList) obj;
                int size = arrayList2.size();
                if (i != 1) {
                    for (int i3 = 0; i3 < size; i3++) {
                        ((nt4) arrayList2.get(i3)).h((Throwable) obj2);
                    }
                    return;
                } else {
                    for (int i4 = 0; i4 < size; i4++) {
                        ((nt4) arrayList2.get(i4)).i();
                    }
                    return;
                }
            case 3:
                ch7 ch7Var = (ch7) obj;
                og7 og7Var = (og7) obj2;
                AtomicInteger atomicInteger = og7Var.o;
                ArrayList arrayList3 = og7Var.b;
                boolean zIsDone = og7Var.isDone();
                boolean z = og7Var.c;
                if (zIsDone || arrayList3 == null) {
                    e07.p("Future was done before all dependencies completed", z);
                    return;
                }
                try {
                    try {
                        try {
                            try {
                                e07.p("Tried to set value from future which is not done", ch7Var.isDone());
                                arrayList3.set(i, ct0.s(ch7Var));
                                iDecrementAndGet = atomicInteger.decrementAndGet();
                                e07.p("Less than 0 remaining futures", iDecrementAndGet >= 0);
                            } catch (Error e) {
                                og7Var.Y.d(e);
                                int iDecrementAndGet2 = atomicInteger.decrementAndGet();
                                e07.p("Less than 0 remaining futures", iDecrementAndGet2 >= 0);
                                if (iDecrementAndGet2 != 0) {
                                    return;
                                }
                                ArrayList arrayList4 = og7Var.b;
                                if (arrayList4 != null) {
                                    sn1Var = og7Var.Y;
                                    arrayList = new ArrayList(arrayList4);
                                }
                            } catch (RuntimeException e2) {
                                if (z) {
                                    og7Var.Y.d(e2);
                                }
                                int iDecrementAndGet3 = atomicInteger.decrementAndGet();
                                e07.p("Less than 0 remaining futures", iDecrementAndGet3 >= 0);
                                if (iDecrementAndGet3 != 0) {
                                    return;
                                }
                                ArrayList arrayList5 = og7Var.b;
                                if (arrayList5 != null) {
                                    sn1Var = og7Var.Y;
                                    arrayList = new ArrayList(arrayList5);
                                }
                            }
                        } catch (ExecutionException e3) {
                            if (z) {
                                og7Var.Y.d(e3.getCause());
                            }
                            int iDecrementAndGet4 = atomicInteger.decrementAndGet();
                            e07.p("Less than 0 remaining futures", iDecrementAndGet4 >= 0);
                            if (iDecrementAndGet4 != 0) {
                                return;
                            }
                            ArrayList arrayList6 = og7Var.b;
                            if (arrayList6 != null) {
                                sn1Var = og7Var.Y;
                                arrayList = new ArrayList(arrayList6);
                            }
                        }
                    } catch (CancellationException unused) {
                        if (z) {
                            og7Var.cancel(false);
                        }
                        int iDecrementAndGet5 = atomicInteger.decrementAndGet();
                        e07.p("Less than 0 remaining futures", iDecrementAndGet5 >= 0);
                        if (iDecrementAndGet5 != 0) {
                            return;
                        }
                        ArrayList arrayList7 = og7Var.b;
                        if (arrayList7 != null) {
                            sn1Var = og7Var.Y;
                            arrayList = new ArrayList(arrayList7);
                        }
                    }
                    if (iDecrementAndGet == 0) {
                        ArrayList arrayList8 = og7Var.b;
                        if (arrayList8 != null) {
                            sn1Var = og7Var.Y;
                            arrayList = new ArrayList(arrayList8);
                            sn1Var.b(arrayList);
                            return;
                        }
                        e07.p(null, og7Var.isDone());
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    int iDecrementAndGet6 = atomicInteger.decrementAndGet();
                    e07.p("Less than 0 remaining futures", iDecrementAndGet6 >= 0);
                    if (iDecrementAndGet6 == 0) {
                        ArrayList arrayList9 = og7Var.b;
                        if (arrayList9 != null) {
                            og7Var.Y.b(new ArrayList(arrayList9));
                        } else {
                            e07.p(null, og7Var.isDone());
                        }
                    }
                    throw th;
                }
            case 4:
                ((w7e) obj).a((Intent) obj2, i);
                return;
            default:
                ((SystemForegroundService) obj2).X.notify(i, (Notification) obj);
                return;
        }
    }

    public /* synthetic */ fo(Object obj, Object obj2, int i, int i2) {
        this.a = i2;
        this.c = obj;
        this.o = obj2;
        this.b = i;
    }

    public fo(BottomSheetBehavior bottomSheetBehavior, View view, int i) {
        this.a = 1;
        this.o = bottomSheetBehavior;
        this.c = view;
        this.b = i;
    }

    public fo(List list, int i, Throwable th) {
        this.a = 2;
        e07.o(list, "initCallbacks cannot be null");
        this.c = new ArrayList(list);
        this.b = i;
        this.o = th;
    }
}
