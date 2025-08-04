package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.LongSparseArray;
import androidx.work.WorkRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class mfd {
    public final axb a;
    public final xwb b;
    public final eef g;
    public final ct3 o;
    public boolean q;
    public boolean r;
    public volatile long s;
    public volatile long t;
    public final boolean u;
    public final boolean v;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final Handler d = new Handler(Looper.getMainLooper());
    public final AtomicLong e = new AtomicLong(1);
    public final Object f = new Object();
    public final ArrayList h = new ArrayList();
    public final LongSparseArray i = new LongSparseArray();
    public final ArrayList j = new ArrayList();
    public final CopyOnWriteArraySet k = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet l = new CopyOnWriteArraySet();
    public boolean p = true;
    public final int n = 5;
    public final int m = 30000;

    public mfd(eef eefVar, dt3 dt3Var, xwb xwbVar, axb axbVar, boolean z, boolean z2) {
        this.g = eefVar;
        this.o = dt3Var;
        this.b = xwbVar;
        this.a = axbVar;
        this.u = z;
        this.v = z2;
        eefVar.m = new lv1(4, this);
    }

    public final zx3 a(pfd pfdVar, long j) {
        try {
            return new zx3(pfdVar.a().put("sequence", j).toString(), j);
        } catch (JSONException e) {
            this.b.reportException("OKSignaling", "signaling.create.command", e);
            return null;
        }
    }

    public final l75 b(long j) {
        l75 l75Var;
        synchronized (this.f) {
            try {
                int iIndexOfKey = this.i.indexOfKey(j);
                if (iIndexOfKey >= 0) {
                    l75Var = (l75) this.i.valueAt(iIndexOfKey);
                    this.i.removeAt(iIndexOfKey);
                } else {
                    l75Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return l75Var;
    }

    public final void c(pfd pfdVar, lfd lfdVar, lfd lfdVar2) {
        synchronized (this.f) {
            try {
                this.b.log("OKSignaling", "<!> postpone send " + pfdVar);
                if (this.v && e(pfdVar, lfdVar, lfdVar2)) {
                    return;
                }
                zx3 zx3VarA = a(pfdVar, this.e.getAndIncrement());
                if (zx3VarA == null) {
                    return;
                }
                this.h.add(new l75(this, pfdVar, zx3VarA, lfdVar, lfdVar2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(pfd pfdVar, boolean z, lfd lfdVar, lfd lfdVar2) {
        synchronized (this.f) {
            try {
                boolean z2 = this.u;
                boolean z3 = false;
                boolean z4 = !z2 && this.q;
                if (z2 && this.r) {
                    z3 = true;
                }
                if (z4 || z3 || z) {
                    zx3 zx3VarA = a(pfdVar, this.e.getAndIncrement());
                    if (zx3VarA == null) {
                        return;
                    }
                    this.i.put(zx3VarA.b, new l75(this, pfdVar, zx3VarA, lfdVar, lfdVar2));
                    this.g.f(zx3VarA.a);
                } else {
                    c(pfdVar, lfdVar, lfdVar2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e(pfd pfdVar, lfd lfdVar, lfd lfdVar2) {
        String strOptString;
        lm8 lm8Var = pfdVar instanceof rfd ? new lm8((rfd) pfdVar, 1) : pfdVar instanceof qfd ? new lm8((qfd) pfdVar, 0) : null;
        if (lm8Var == null) {
            return false;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        while (size > 0) {
            if (size <= 0) {
                throw new IndexOutOfBoundsException("No more elements in the list");
            }
            int i = size - 1;
            vfd vfdVarD = lm8Var.D(((l75) arrayList.get(i)).a);
            if (!vfdVarD.equals(sfd.a)) {
                if (vfdVarD instanceof ufd) {
                    l75 l75Var = (l75) arrayList.get(i);
                    long jLongValue = Long.valueOf(l75Var.b).longValue();
                    pfd pfdVar2 = ((ufd) vfdVarD).a;
                    zx3 zx3VarA = a(pfdVar2, jLongValue);
                    l75 l75Var2 = zx3VarA != null ? new l75(this, pfdVar2, zx3VarA, lfdVar, lfdVar2) : null;
                    if (l75Var2 == null) {
                        return false;
                    }
                    try {
                        if (l75Var.e != null) {
                            l75Var.f.c.post(new oc4(17, l75Var));
                        }
                    } catch (Throwable th) {
                        try {
                            strOptString = l75Var.a.a().optString("command");
                        } catch (JSONException unused) {
                            strOptString = "";
                        }
                        this.b.logException("SignalingCommandQueueIterator", rf0.h("Error on discard command ", strOptString), th);
                    }
                    arrayList.set(i, l75Var2);
                } else if (!vfdVarD.equals(tfd.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                return true;
            }
            size = i;
        }
        return false;
    }

    public final void f(final JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("type");
        long jOptLong = jSONObject.optLong("stamp", 0L);
        if (jOptLong != 0) {
            this.s = Math.max(jOptLong, this.s);
        }
        if (string.equals("response")) {
            String strOptString = jSONObject.optString("response", null);
            long j = jSONObject.getLong("sequence");
            if (!"recover".equals(strOptString) || this.u) {
                l75 l75VarB = b(j);
                final lfd lfdVar = l75VarB != null ? l75VarB.d : null;
                if (lfdVar != null) {
                    final int i = 0;
                    this.c.post(new Runnable(this) { // from class: kfd
                        public final /* synthetic */ mfd b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i) {
                                case 0:
                                    lfd lfdVar2 = lfdVar;
                                    mfd mfdVar = this.b;
                                    xwb xwbVar = mfdVar.b;
                                    try {
                                        boolean z = lfdVar2 instanceof wu0;
                                        JSONObject jSONObject2 = jSONObject;
                                        if (z) {
                                            ((wu0) lfdVar2).k(jSONObject2);
                                        } else if (mfdVar.p) {
                                            lfdVar2.k(jSONObject2);
                                        } else {
                                            xwbVar.log("OKSignaling", "<!> ignoring " + jSONObject2);
                                        }
                                        break;
                                    } catch (Exception e) {
                                        xwbVar.reportException("OKSignaling", "signaling.response", e);
                                        return;
                                    }
                                default:
                                    lfd lfdVar3 = lfdVar;
                                    mfd mfdVar2 = this.b;
                                    xwb xwbVar2 = mfdVar2.b;
                                    try {
                                        boolean z2 = lfdVar3 instanceof wu0;
                                        JSONObject jSONObject3 = jSONObject;
                                        if (z2) {
                                            ((wu0) lfdVar3).k(jSONObject3);
                                        } else if (mfdVar2.p) {
                                            lfdVar3.k(jSONObject3);
                                        } else {
                                            xwbVar2.log("OKSignaling", "<!> ignoring " + jSONObject3);
                                        }
                                        break;
                                    } catch (Exception e2) {
                                        xwbVar2.reportException("OKSignaling", "signaling.response", e2);
                                        return;
                                    }
                            }
                        }
                    });
                    return;
                }
                return;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("messages");
            if (jSONArrayOptJSONArray != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    f(jSONArrayOptJSONArray.getJSONObject(i2));
                }
            }
            synchronized (this.f) {
                for (int i3 = 0; i3 < this.i.size(); i3++) {
                    try {
                        zx3 zx3Var = ((l75) this.i.valueAt(i3)).c;
                        if (zx3Var.b <= j) {
                            this.g.f(zx3Var.a);
                        }
                    } finally {
                    }
                }
            }
            return;
        }
        if (!string.equals("notification")) {
            if (string.equals("error")) {
                if (!jSONObject.has("sequence")) {
                    this.c.post(new ncd(this, jSONObject, "listener.response.error", 2));
                    return;
                }
                long j2 = jSONObject.getLong("sequence");
                l75 l75VarB2 = b(j2);
                final lfd lfdVar2 = l75VarB2 == null ? null : l75VarB2.e;
                if (lfdVar2 != null) {
                    final int i4 = 1;
                    this.c.post(new Runnable(this) { // from class: kfd
                        public final /* synthetic */ mfd b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i4) {
                                case 0:
                                    lfd lfdVar22 = lfdVar2;
                                    mfd mfdVar = this.b;
                                    xwb xwbVar = mfdVar.b;
                                    try {
                                        boolean z = lfdVar22 instanceof wu0;
                                        JSONObject jSONObject2 = jSONObject;
                                        if (z) {
                                            ((wu0) lfdVar22).k(jSONObject2);
                                        } else if (mfdVar.p) {
                                            lfdVar22.k(jSONObject2);
                                        } else {
                                            xwbVar.log("OKSignaling", "<!> ignoring " + jSONObject2);
                                        }
                                        break;
                                    } catch (Exception e) {
                                        xwbVar.reportException("OKSignaling", "signaling.response", e);
                                        return;
                                    }
                                default:
                                    lfd lfdVar3 = lfdVar2;
                                    mfd mfdVar2 = this.b;
                                    xwb xwbVar2 = mfdVar2.b;
                                    try {
                                        boolean z2 = lfdVar3 instanceof wu0;
                                        JSONObject jSONObject3 = jSONObject;
                                        if (z2) {
                                            ((wu0) lfdVar3).k(jSONObject3);
                                        } else if (mfdVar2.p) {
                                            lfdVar3.k(jSONObject3);
                                        } else {
                                            xwbVar2.log("OKSignaling", "<!> ignoring " + jSONObject3);
                                        }
                                        break;
                                    } catch (Exception e2) {
                                        xwbVar2.reportException("OKSignaling", "signaling.response", e2);
                                        return;
                                    }
                            }
                        }
                    });
                }
                String string2 = jSONObject.getString("error");
                if (!"service-unavailable".equals(string2)) {
                    this.a.log(tqd.app_event, "rtc.cmd.error." + string2, (String) null);
                    this.c.post(new ncd(this, jSONObject, "signaling.listener.response.error.seq", 2));
                    return;
                }
                this.a.log(tqd.app_event, "rtc.cmd.service.unavailable", (String) null);
                if (!jSONObject.optBoolean("recoverable", false)) {
                    this.c.post(new ncd(this, jSONObject, "signaling.listener.response.error.seq", 2));
                    return;
                }
                synchronized (this.f) {
                    try {
                        int iIndexOfKey = this.i.indexOfKey(j2);
                        l75 l75Var = iIndexOfKey >= 0 ? (l75) this.i.valueAt(iIndexOfKey) : null;
                        if (l75Var != null) {
                            zx3 zx3Var2 = l75Var.c;
                            long j3 = zx3Var2.d + 1;
                            zx3Var2.d = j3;
                            if (j3 >= this.n) {
                                this.b.log("OKSignaling", "<!> quit retrying " + ((dt3) this.o).a + " " + zx3Var2);
                                this.b.reportException("OKSignaling", "signaling.retry", new RuntimeException("retry.fail"));
                                this.i.removeAt(iIndexOfKey);
                                return;
                            }
                            q36 q36Var = new q36((Object) this, (Object) zx3Var2, false, 5);
                            this.j.add(q36Var);
                            this.b.log("OKSignaling", "<!> retrying " + zx3Var2);
                            this.d.postDelayed(q36Var, zx3Var2.c);
                            long j4 = zx3Var2.c * 2;
                            zx3Var2.c = j4;
                            zx3Var2.c = Math.min(j4, this.m);
                        }
                        return;
                    } finally {
                    }
                }
            }
            return;
        }
        if ("connection".equals(jSONObject.getString("notification"))) {
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("recoverMessages");
            if (jSONArrayOptJSONArray2 != null && this.u) {
                for (int i5 = 0; i5 < jSONArrayOptJSONArray2.length(); i5++) {
                    f(jSONArrayOptJSONArray2.getJSONObject(i5));
                }
            }
            String string3 = jSONObject.getJSONObject("conversation").getString("id");
            this.b.log("OKSignaling", "cur cid=" + ((dt3) this.o).a + ", new cid=" + string3);
            ct3 ct3Var = this.o;
            if (ct3Var instanceof dt3) {
                ((dt3) ct3Var).a = string3;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("conversationParams");
            if (jSONObjectOptJSONObject != null) {
                long jOptLong2 = jSONObjectOptJSONObject.optLong("activityTimeout", -1L);
                if (jOptLong2 > 0) {
                    eef eefVar = this.g;
                    eefVar.getClass();
                    eefVar.i = Math.max(Math.max(jOptLong2 / 2, jOptLong2 - 60000), WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
                    if (eefVar.r > 0) {
                        eefVar.r = Math.max(Math.min(jOptLong2 / 4, 61000L), 11000L);
                    }
                    eefVar.q.n("updateTimeoutMS timeoutMS=" + eefVar.i + " serverPingTimeoutMs=" + eefVar.r);
                }
            }
            synchronized (this.f) {
                this.r = true;
                if (!this.q || this.u) {
                    this.q = true;
                    while (!this.h.isEmpty()) {
                        l75 l75Var2 = (l75) this.h.remove(0);
                        zx3 zx3Var3 = l75Var2.c;
                        this.b.log("OKSignaling", "send postponed " + zx3Var3);
                        zx3 zx3Var4 = l75Var2.c;
                        this.i.put(zx3Var4.b, l75Var2);
                        this.g.f(zx3Var4.a);
                    }
                } else {
                    long j5 = this.t;
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("stamp", j5);
                        zx3 zx3VarA = a(x87.d(jSONObject2, "recover"), this.e.getAndIncrement());
                        if (zx3VarA != null) {
                            this.g.f(zx3VarA.a);
                        }
                    } catch (JSONException e) {
                        this.b.reportException("OKSignaling", "signaling.recover", e);
                    }
                }
            }
        }
        this.c.post(new sbc(this, 19, jSONObject));
    }

    public final void g() {
        this.g.b();
        synchronized (this.f) {
            try {
                Iterator it = this.j.iterator();
                while (it.hasNext()) {
                    this.d.removeCallbacks((Runnable) it.next());
                }
                this.j.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(x66 x66Var, lfd lfdVar) {
        d(x66Var, false, lfdVar, null);
    }

    public final void i(pfd pfdVar) {
        d(pfdVar, false, null, null);
    }

    public final void j(JSONObject jSONObject, lfd lfdVar, lfd lfdVar2) {
        d(new x66(jSONObject), false, lfdVar, lfdVar2);
    }
}
