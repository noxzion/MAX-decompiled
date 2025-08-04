package defpackage;

import android.graphics.Bitmap;
import android.os.RemoteException;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.webrtc.DumpCallback;
import org.webrtc.DumpSource;
import org.webrtc.PeerConnectionFactory;

/* loaded from: classes2.dex */
public final /* synthetic */ class tw0 implements Runnable {
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ tw0(u48 u48Var, AtomicInteger atomicInteger, List list, ArrayList arrayList, int i) {
        this.a = 2;
        this.c = u48Var;
        this.o = atomicInteger;
        this.X = list;
        this.Y = arrayList;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        switch (this.a) {
            case 0:
                gx0 gx0Var = (gx0) this.c;
                String str = (String) this.o;
                int i = this.b;
                Set<DumpSource> set = (Set) this.X;
                DumpCallback dumpCallback = (DumpCallback) this.Y;
                gx0Var.getClass();
                try {
                    PeerConnectionFactory peerConnectionFactory = gx0Var.o1.d;
                    if (peerConnectionFactory != null) {
                        peerConnectionFactory.submitDumpRequest(str, (int) TimeUnit.SECONDS.toMillis(i), set, dumpCallback);
                        break;
                    } else {
                        break;
                    }
                } catch (Throwable th) {
                    gx0Var.Z0.logException("OKRTCCall", "Error starting local audio dump", th);
                    return;
                }
            case 1:
                int i2 = this.b + 1;
                k61 k61Var = (k61) ((s16) this.X);
                c6 c6Var = (c6) ((s16) this.Y);
                p61 p61Var = (p61) this.c;
                p61Var.getClass();
                ViewPager2 viewPager2 = (ViewPager2) this.o;
                if (!viewPager2.isInLayout()) {
                    k61Var.invoke();
                    break;
                } else if (i2 != 5) {
                    viewPager2.post(new tw0(p61Var, viewPager2, i2, k61Var, c6Var, 1));
                    break;
                } else {
                    c6Var.invoke();
                    break;
                }
            case 2:
                u48 u48Var = (u48) this.c;
                u48Var.getClass();
                int iIncrementAndGet = ((AtomicInteger) this.o).incrementAndGet();
                List list = (List) this.X;
                if (iIncrementAndGet == list.size()) {
                    int i3 = 0;
                    while (true) {
                        List list2 = (List) this.Y;
                        if (i3 >= list2.size()) {
                            break;
                        } else {
                            ch7 ch7Var = (ch7) list2.get(i3);
                            if (ch7Var != null) {
                                try {
                                    bitmap = (Bitmap) swb.u(ch7Var);
                                } catch (CancellationException | ExecutionException e) {
                                    ez3.u(e, "Failed to get bitmap");
                                }
                            } else {
                                bitmap = null;
                            }
                            u48Var.g.t(qa7.g((l68) list.get(i3), bitmap), this.b + i3);
                            i3++;
                        }
                    }
                }
                break;
            default:
                ld8 ld8Var = (ld8) this.Y;
                md8 md8Var = (md8) this.c;
                if (!md8Var.f.i()) {
                    boolean zIsActive = md8Var.j.a.a.isActive();
                    v1d v1dVar = (v1d) this.o;
                    int i4 = this.b;
                    pd8 pd8Var = (pd8) this.X;
                    if (!zIsActive) {
                        StringBuilder sb = new StringBuilder("Ignore incoming session command before initialization. command=");
                        sb.append(v1dVar == null ? Integer.valueOf(i4) : v1dVar.b);
                        sb.append(", pid=");
                        sb.append(pd8Var.a.b);
                        ez3.j0(sb.toString());
                        break;
                    } else {
                        ic8 ic8VarR = md8Var.R(pd8Var);
                        nxc nxcVar = md8Var.e;
                        if (v1dVar != null) {
                            if (!nxcVar.P(ic8VarR, v1dVar)) {
                            }
                        } else if (!nxcVar.O(ic8VarR, i4)) {
                        }
                        try {
                            ld8Var.b(ic8VarR);
                            break;
                        } catch (RemoteException e2) {
                            ez3.k0("Exception in " + ic8VarR, e2);
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ tw0(Object obj, Object obj2, int i, Object obj3, Object obj4, int i2) {
        this.a = i2;
        this.c = obj;
        this.o = obj2;
        this.b = i;
        this.X = obj3;
        this.Y = obj4;
    }
}
