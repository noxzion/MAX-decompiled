package defpackage;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.SurfaceTexture;
import android.util.SparseArray;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.media3.transformer.ExportException;
import com.google.android.gms.tasks.Task;
import com.my.tracker.obfuscated.x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import one.me.webapp.settings.WebAppSettingsScreen;
import one.me.webapp.settings.WebAppsSettingScreen;
import ru.ok.messages.video.fetcher.FetcherException;
import ru.ok.messages.video.widgets.VideoView;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class xle implements uw9, lh7, nf3, l7e, h73, of3, j26, tce, bid, hx9, otc, aqf, mr6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xle() {
        this.a = 9;
        this.b = rxe.UPLOADING;
    }

    @Override // defpackage.uw9
    public nsf M(View view, nsf nsfVar) {
        Toolbar toolbar = (Toolbar) ((mif) this.b).b;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) toolbar.getLayoutParams();
        lsf lsfVar = nsfVar.a;
        marginLayoutParams.topMargin = lsfVar.f(7).b;
        toolbar.setLayoutParams(marginLayoutParams);
        at7.f(toolbar, lsfVar.f(7).c);
        at7.g(toolbar, lsfVar.f(7).a);
        return nsfVar;
    }

    @Override // defpackage.l7e
    public Object a() {
        SQLiteDatabase sQLiteDatabaseM;
        int i = 1;
        Object obj = this.b;
        switch (this.a) {
            case 3:
                xic xicVar = (xic) ((a03) obj);
                xicVar.getClass();
                int i2 = e03.e;
                nxc nxcVar = new nxc(6);
                HashMap map = new HashMap();
                sQLiteDatabaseM = xicVar.m();
                sQLiteDatabaseM.beginTransaction();
                try {
                    e03 e03Var = (e03) xic.n0(sQLiteDatabaseM.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new xz(xicVar, map, nxcVar, 28));
                    sQLiteDatabaseM.setTransactionSuccessful();
                    return e03Var;
                } finally {
                }
            case 4:
                xic xicVar2 = (xic) ((a15) obj);
                long jA = xicVar2.b.a() - xicVar2.o.d;
                sQLiteDatabaseM = xicVar2.m();
                sQLiteDatabaseM.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(jA)};
                    xic.n0(sQLiteDatabaseM.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new sic(i, xicVar2));
                    int iDelete = sQLiteDatabaseM.delete("events", "timestamp_ms < ?", strArr);
                    sQLiteDatabaseM.setTransactionSuccessful();
                    sQLiteDatabaseM.endTransaction();
                    return Integer.valueOf(iDelete);
                } finally {
                }
            case 5:
                xic xicVar3 = (xic) ((vxe) obj).i;
                sQLiteDatabaseM = xicVar3.m();
                sQLiteDatabaseM.beginTransaction();
                try {
                    sQLiteDatabaseM.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseM.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + xicVar3.b.a()).execute();
                    sQLiteDatabaseM.setTransactionSuccessful();
                    return null;
                } finally {
                }
            default:
                etf etfVar = (etf) obj;
                Iterator it = ((Iterable) ((xic) etfVar.b).o(new lpa(18))).iterator();
                while (it.hasNext()) {
                    etfVar.c.a((hb0) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // defpackage.nf3, defpackage.of3
    public void accept(Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 2:
                ((nqe) obj2).d((ExportException) obj);
                break;
            default:
                ((zxe) obj2).a((wve) obj);
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        vb5 vb5Var;
        vb5 vb5Var2;
        switch (this.a) {
            case 9:
                yxe yxeVar = (yxe) obj;
                yxeVar.getClass();
                pec pecVarA = pec.a(1, "SELECT * FROM uploads WHERE upload_status=?");
                pecVarA.j(1, ((rxe) this.b).a);
                return new ox7(new wxe(yxeVar, pecVarA, 1));
            default:
                xb5 xb5Var = (xb5) obj;
                Object y79Var = null;
                if (xb5Var != null) {
                    List<vb5> list = xb5Var.b;
                    if (!list.isEmpty()) {
                        n10 n10Var = (n10) this.b;
                        m10 m10Var = n10Var.l;
                        boolean z = m10Var != null && m10Var.d;
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                vb5Var = (vb5) it.next();
                                if (vb5Var.a == 2) {
                                }
                            } else {
                                vb5Var = null;
                            }
                        }
                        if (vb5Var != null) {
                            y79Var = new xy3(xb5Var.a, vb5Var.b, n10Var.k, n10Var.c, n10Var.a, n10Var.g, n10Var.n, z, n10Var.p, n10Var.q, n10Var.e, n10Var.f);
                        } else {
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    vb5Var2 = (vb5) it2.next();
                                    if (vb5Var2.a == 1) {
                                    }
                                } else {
                                    vb5Var2 = null;
                                }
                            }
                            if (vb5Var2 != null) {
                                y79Var = new uj6(xb5Var.a, vb5Var2.b, n10Var.k, n10Var.c, n10Var.a, n10Var.g, n10Var.n, z, n10Var.p, n10Var.q, n10Var.e, n10Var.f);
                            } else {
                                ArrayList<vb5> arrayList = new ArrayList();
                                for (vb5 vb5Var3 : list) {
                                    if (vb5Var3.a == 3) {
                                        arrayList.add(vb5Var3);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    arrayList = null;
                                }
                                if (arrayList != null) {
                                    ArrayList arrayList2 = new ArrayList(arrayList.size());
                                    for (vb5 vb5Var4 : arrayList) {
                                        try {
                                            arrayList2.add(new w79(vb5Var4.c, vb5Var4.b, vb5Var4.d, vb5Var4.e));
                                        } catch (Throwable th) {
                                            throw new RuntimeException(th);
                                        }
                                    }
                                    y79Var = new y79(xb5Var.a, arrayList2, n10Var.k, n10Var.c, n10Var.a, n10Var.n, z, n10Var.p, n10Var.q);
                                }
                            }
                        }
                    }
                }
                udd.p("VideoRipper", "getVideoContent: processFetchResult for videoContent %s", y79Var);
                return y79Var;
        }
    }

    @Override // defpackage.h73
    public void b(x63 x63Var) {
        switch (this.a) {
            case 6:
                bye byeVar = (bye) this.b;
                byeVar.getClass();
                udd.q("bye", "clear: ");
                synchronized (byeVar) {
                    byeVar.a.clear().e(((zxe) byeVar.b.getValue()).clear()).a();
                }
                if (x63Var.h()) {
                    return;
                }
                x63Var.b();
                return;
            default:
                ((Map) ((dye) this.b).b).clear();
                x63Var.b();
                return;
        }
    }

    public void c(Display display) {
        u4f u4fVar = (u4f) this.b;
        if (display == null) {
            u4fVar.i = -9223372036854775807L;
            u4fVar.j = -9223372036854775807L;
        } else {
            u4fVar.getClass();
            long refreshRate = (long) (1.0E9d / display.getRefreshRate());
            u4fVar.i = refreshRate;
            u4fVar.j = (refreshRate * 80) / 100;
        }
    }

    @Override // defpackage.mr6
    public void f(nr6 nr6Var) {
        ewf ewfVar = (ewf) this.b;
        ewfVar.getClass();
        try {
            lr6 lr6VarC = nr6Var.c();
            if (lr6VarC != null) {
                ewfVar.b.j(lr6VarC);
            }
        } catch (IllegalStateException e) {
            e.getMessage();
        }
    }

    @Override // defpackage.otc
    public int i(int i) {
        switch (this.a) {
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return ((yof) ((pg7) ((WebAppSettingsScreen) this.b).Z.C(i))).a();
            default:
                yof yofVar = (yof) ((pg7) ((WebAppsSettingScreen) this.b).o.C(i));
                if (yofVar.a() != 0) {
                    return yofVar.a();
                }
                return 0;
        }
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        kqe kqeVar = (kqe) this.b;
        ig8 ig8Var = (ig8) obj;
        kqeVar.t.getClass();
        o55 o55VarA = kqeVar.q.a();
        String str = ig8Var.b;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "onCompleted", null);
        }
        gg8 gg8Var = ig8Var.a;
        gg8Var.f.set(o55VarA);
        gg8Var.g.set(null);
        ig8Var.a();
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) {
        int i;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 13:
                xcf xcfVar = (xcf) this.b;
                xcfVar.getClass();
                if (g02.w0 == null) {
                    g02.w0 = new g02(19);
                }
                g02 g02Var = g02.w0;
                f2b f2bVar = new f2b(xcfVar, 15, ihdVar);
                g02Var.getClass();
                String str = xcfVar.a;
                if (str.length() == 0) {
                    new IllegalArgumentException("Video identifier cannot be empty");
                    f2bVar.j();
                    break;
                } else {
                    try {
                        cqc.r(str).e(new s5c(f2bVar, new cqc(), false, 10));
                        break;
                    } catch (IOException e) {
                        f2bVar.j();
                        e.printStackTrace();
                        return;
                    }
                }
            default:
                pvf pvfVar = (pvf) this.b;
                String[] strArr = {pvfVar.a};
                ovf ovfVar = pvfVar.b;
                ovfVar.execute(strArr);
                SparseArray sparseArray = (SparseArray) ovfVar.get();
                if (sparseArray != null && sparseArray.size() != 0) {
                    ArrayList arrayList = new ArrayList();
                    int size = sparseArray.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        sparseArray.keyAt(i2);
                        qvf qvfVar = (qvf) sparseArray.valueAt(i2);
                        wu5 wu5Var = qvfVar.a;
                        if (wu5Var != null && (i = wu5Var.e) > 0 && !(z = wu5Var.f) && !(z2 = wu5Var.g)) {
                            arrayList.add(new vb5(z ? 2 : z2 ? 1 : 3, -1, wu5Var.c, i, qvfVar.b));
                        }
                    }
                    if (arrayList.isEmpty()) {
                        ihdVar.onError(new FetcherException(4, "Can't find any link"));
                        break;
                    } else if (!ihdVar.h()) {
                        ihdVar.a(new xb5("YouTube", arrayList));
                        break;
                    }
                } else if (!ihdVar.h()) {
                    ihdVar.onError(new FetcherException(4, "Can't get video link"));
                    break;
                }
                break;
        }
    }

    @Override // defpackage.hx9
    public void l(Task task) {
        switch (this.a) {
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                kef.b((Intent) this.b);
                break;
            case 18:
                ((ssf) this.b).b.d(null);
                break;
            case 19:
                ((ScheduledFuture) this.b).cancel(false);
                break;
            default:
                x.b.a((x.c) this.b, task);
                break;
        }
    }

    public /* synthetic */ xle(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public /* synthetic */ xle(VideoView videoView, SurfaceTexture surfaceTexture) {
        this.a = 12;
        this.b = videoView;
    }
}
