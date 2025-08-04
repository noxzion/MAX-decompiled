package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes.dex */
public final class jl4 extends Handler {
    public final HandlerThread a;
    public final vuf b;
    public final ul4 c;
    public final Handler d;
    public final ArrayList e;
    public final HashMap f;
    public int g;
    public boolean h;
    public int i;
    public int j;
    public int k;
    public boolean l;

    public jl4(HandlerThread handlerThread, o64 o64Var, p64 p64Var, Handler handler, boolean z) {
        super(handlerThread.getLooper());
        this.a = handlerThread;
        this.b = o64Var;
        this.c = p64Var;
        this.d = handler;
        this.i = 3;
        this.j = 5;
        this.h = z;
        this.e = new ArrayList();
        this.f = new HashMap();
    }

    public static zj4 a(zj4 zj4Var, int i, int i2) {
        return new zj4(zj4Var.a, i, zj4Var.c, System.currentTimeMillis(), zj4Var.e, i2, 0, zj4Var.h);
    }

    public final zj4 b(String str, boolean z) {
        int iC = c(str);
        if (iC != -1) {
            return (zj4) this.e.get(iC);
        }
        if (!z) {
            return null;
        }
        try {
            return ((o64) this.b).d(str);
        } catch (IOException e) {
            ez3.B("Failed to load download: " + str, e);
            return null;
        }
    }

    public final int c(String str) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i >= arrayList.size()) {
                return -1;
            }
            if (((zj4) arrayList.get(i)).a.a.equals(str)) {
                return i;
            }
            i++;
        }
    }

    public final void d(zj4 zj4Var) {
        int i = zj4Var.b;
        oyb.k((i == 3 || i == 4) ? false : true);
        int iC = c(zj4Var.a.a);
        ArrayList arrayList = this.e;
        if (iC == -1) {
            arrayList.add(zj4Var);
            Collections.sort(arrayList, new xb4(2));
        } else {
            boolean z = zj4Var.c != ((zj4) arrayList.get(iC)).c;
            arrayList.set(iC, zj4Var);
            if (z) {
                Collections.sort(arrayList, new xb4(2));
            }
        }
        try {
            ((o64) this.b).i(zj4Var);
        } catch (IOException e) {
            ez3.B("Failed to update index.", e);
        }
        this.d.obtainMessage(3, new il4(zj4Var, false, new ArrayList(arrayList), null)).sendToTarget();
    }

    public final zj4 e(zj4 zj4Var, int i, int i2) {
        oyb.k((i == 3 || i == 4) ? false : true);
        zj4 zj4VarA = a(zj4Var, i, i2);
        d(zj4VarA);
        return zj4VarA;
    }

    public final void f(zj4 zj4Var, int i) {
        if (i == 0) {
            if (zj4Var.b == 1) {
                e(zj4Var, 0, 0);
            }
        } else if (i != zj4Var.f) {
            int i2 = zj4Var.b;
            if (i2 == 0 || i2 == 2) {
                i2 = 1;
            }
            d(new zj4(zj4Var.a, i2, zj4Var.c, System.currentTimeMillis(), zj4Var.e, i, 0, zj4Var.h));
        }
    }

    public final void g() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i >= arrayList.size()) {
                return;
            }
            zj4 zj4Var = (zj4) arrayList.get(i);
            HashMap map = this.f;
            ll4 ll4Var = (ll4) map.get(zj4Var.a.a);
            ul4 ul4Var = this.c;
            int i3 = zj4Var.b;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        ll4Var.getClass();
                        oyb.k(!ll4Var.o);
                        if (this.h || this.g != 0 || i2 >= this.i) {
                            e(zj4Var, 0, 0);
                            ll4Var.a(false);
                        }
                    } else {
                        if (i3 != 5 && i3 != 7) {
                            throw new IllegalStateException();
                        }
                        if (ll4Var != null) {
                            if (!ll4Var.o) {
                                ll4Var.a(false);
                            }
                        } else if (!this.l) {
                            pl4 pl4Var = zj4Var.a;
                            ll4 ll4Var2 = new ll4(zj4Var.a, ((p64) ul4Var).a(pl4Var), zj4Var.h, true, this.j, this);
                            map.put(pl4Var.a, ll4Var2);
                            this.l = true;
                            ll4Var2.start();
                        }
                    }
                } else if (ll4Var != null) {
                    oyb.k(!ll4Var.o);
                    ll4Var.a(false);
                }
            } else if (ll4Var != null) {
                oyb.k(!ll4Var.o);
                ll4Var.a(false);
            } else if (this.h || this.g != 0 || this.k >= this.i) {
                ll4Var = null;
            } else {
                zj4 zj4VarE = e(zj4Var, 2, 0);
                pl4 pl4Var2 = zj4VarE.a;
                ll4 ll4Var3 = new ll4(zj4VarE.a, ((p64) ul4Var).a(pl4Var2), zj4VarE.h, false, this.j, this);
                map.put(pl4Var2.a, ll4Var3);
                int i4 = this.k;
                this.k = i4 + 1;
                if (i4 == 0) {
                    sendEmptyMessageDelayed(12, MultiFileUploader.UPLOAD_NEXT_INTERVAL);
                }
                ll4Var3.start();
                ll4Var = ll4Var3;
            }
            if (ll4Var != null && !ll4Var.o) {
                i2++;
            }
            i++;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0328  */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.String] */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void handleMessage(android.os.Message r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1178
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl4.handleMessage(android.os.Message):void");
    }
}
