package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.util.Base64;
import android.util.Log;
import android.util.Size;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import one.me.calls.ui.ui.call.panels.CallBottomPanelWidget;
import one.me.sdk.zoom.ZoomableDraweeView;
import org.apache.commons.logging.LogFactory;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.StatsObserver;
import org.webrtc.StatsReport;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.messages.contacts.profile.FrgContactAvatar;
import ru.ok.messages.media.mediabar.ActLocalMedias;
import ru.ok.messages.views.widgets.SlideOutLayout;
import ru.ok.tamtam.android.emoji.font.LoadEmojiFontWorker;

/* loaded from: classes2.dex */
public final /* synthetic */ class xz implements bid, e21, au, of3, l7e, tn1, StatsObserver, byb, y1e, dwf, m9e, r3e, ou9, m48, lh7, ld8, zt, x4e, vic {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ xz(md8 md8Var, v1d v1dVar, Bundle bundle, ResultReceiver resultReceiver) {
        this.a = 17;
        this.b = md8Var;
        this.c = bundle;
        this.o = resultReceiver;
    }

    @Override // defpackage.l7e
    public Object a() {
        ia4 ia4Var = (ia4) this.b;
        xic xicVar = (xic) ia4Var.d;
        xicVar.getClass();
        hb0 hb0Var = (hb0) this.c;
        t3b t3bVar = hb0Var.c;
        i90 i90Var = (i90) this.o;
        String str = i90Var.a;
        if (Log.isLoggable("TRuntime.".concat("SQLiteEventStore"), 3)) {
            new StringBuilder("Storing event with priority=").append(t3bVar);
        }
        ((Long) xicVar.o(new xz(xicVar, i90Var, hb0Var, 27))).getClass();
        ia4Var.a.a(hb0Var, 1, false);
        return null;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 3:
                y52 y52Var = (y52) obj;
                ((t52) this.b).getClass();
                Set set = (Set) this.c;
                a62 a62VarA = t52.G(y52Var, set).a();
                a62VarA.o = (h62) this.o;
                t52.a0(y52Var, set, a62VarA.a());
                break;
            case 20:
                xia xiaVar = (xia) obj;
                vd9 vd9Var = (vd9) this.b;
                vd9Var.getClass();
                Uri uri = (Uri) xiaVar.a;
                Uri uri2 = (Uri) xiaVar.b;
                if (uri2.equals(Uri.EMPTY)) {
                    uri2 = null;
                }
                ((ActLocalMedias) vd9Var.c).r0(uri, (File) this.c, uri2, (File) this.o, null);
                break;
            default:
                vl6 vl6Var = (vl6) obj;
                tae taeVar = (tae) this.b;
                taeVar.getClass();
                boolean z = vl6Var.a;
                ea6 ea6Var = (ea6) this.o;
                if (!z) {
                    taeVar.z0 = (int) vl6Var.b;
                    long jNanoTime = System.nanoTime();
                    long j = taeVar.A0;
                    if (j == 0 || Math.abs(jNanoTime - j) > 1000000000) {
                        taeVar.A0 = jNanoTime;
                        if (ea6Var != null) {
                            int i = taeVar.z0;
                            udd.p(LoadEmojiFontWorker.TAG, "onDownloadEmojiFontProgressChange %d", Integer.valueOf(i));
                            ((LoadEmojiFontWorker) ea6Var.b).state = new si7(i);
                            break;
                        }
                    }
                } else {
                    t97 t97Var = taeVar.c;
                    kp kpVar = ((j2b) ((g2b) t97Var.getValue())).c;
                    ((j2b) ((g2b) t97Var.getValue())).b.getClass();
                    kpVar.l("app.extra.downloaded.emoji.font.url", "");
                    taeVar.d((File) this.c, ea6Var);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.vic
    /* renamed from: apply, reason: collision with other method in class */
    public Object mo132apply(Object obj) {
        String str;
        int i;
        int i2;
        long jInsert;
        qn7 qn7Var;
        String str2 = "bytes";
        Object obj2 = null;
        int i3 = 6;
        int i4 = 5;
        int i5 = 4;
        int i6 = 3;
        qn7 qn7Var2 = qn7.CACHE_FULL;
        int i7 = 2;
        Object obj3 = this.o;
        Object obj4 = this.c;
        int i8 = 0;
        Object obj5 = this.b;
        int i9 = 1;
        switch (this.a) {
            case 26:
                Cursor cursor = (Cursor) obj;
                xic xicVar = (xic) obj5;
                xicVar.getClass();
                while (cursor.moveToNext()) {
                    long j = cursor.getLong(0);
                    int i10 = cursor.getInt(7) != 0 ? i9 : 0;
                    yd3 yd3Var = new yd3();
                    yd3Var.f = new HashMap();
                    String string = cursor.getString(i9);
                    if (string == null) {
                        throw new NullPointerException("Null transportName");
                    }
                    yd3Var.a = string;
                    yd3Var.d = Long.valueOf(cursor.getLong(i7));
                    yd3Var.e = Long.valueOf(cursor.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor.getString(4);
                        yd3Var.c = new cx4(string2 == null ? xic.Y : new cy4(string2), cursor.getBlob(5));
                        str = str2;
                        i = i9;
                        i2 = 6;
                    } else {
                        String string3 = cursor.getString(4);
                        cy4 cy4Var = string3 == null ? xic.Y : new cy4(string3);
                        Cursor cursorQuery = xicVar.m().query("event_payloads", new String[]{str2}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList = new ArrayList();
                            int length = 0;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(0);
                                arrayList.add(blob);
                                length += blob.length;
                            }
                            byte[] bArr = new byte[length];
                            int i11 = 0;
                            int length2 = 0;
                            while (i11 < arrayList.size()) {
                                byte[] bArr2 = (byte[]) arrayList.get(i11);
                                String str3 = str2;
                                ArrayList arrayList2 = arrayList;
                                System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                                length2 += bArr2.length;
                                i11++;
                                arrayList = arrayList2;
                                str2 = str3;
                            }
                            str = str2;
                            i = 1;
                            cursorQuery.close();
                            yd3Var.c = new cx4(cy4Var, bArr);
                            i2 = 6;
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    }
                    if (!cursor.isNull(i2)) {
                        yd3Var.b = Integer.valueOf(cursor.getInt(i2));
                    }
                    ((List) obj4).add(new fa0(j, (hb0) obj3, yd3Var.c()));
                    i9 = i;
                    str2 = str;
                    obj2 = null;
                    i7 = 2;
                }
                return obj2;
            case 27:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                xic xicVar2 = (xic) obj5;
                long jSimpleQueryForLong = xicVar2.m().compileStatement("PRAGMA page_size").simpleQueryForLong() * xicVar2.m().compileStatement("PRAGMA page_count").simpleQueryForLong();
                j90 j90Var = xicVar2.o;
                i90 i90Var = (i90) obj4;
                if (jSimpleQueryForLong >= j90Var.a) {
                    xicVar2.U(1L, qn7Var2, i90Var.a);
                    return -1L;
                }
                hb0 hb0Var = (hb0) obj3;
                Long lN = xic.n(sQLiteDatabase, hb0Var);
                if (lN != null) {
                    jInsert = lN.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", hb0Var.a);
                    contentValues.put(LogFactory.PRIORITY_KEY, Integer.valueOf(w3b.a(hb0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr3 = hb0Var.b;
                    if (bArr3 != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr3, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                byte[] bArr4 = i90Var.c.b;
                int length3 = bArr4.length;
                int i12 = j90Var.e;
                boolean z = length3 <= i12;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", i90Var.a);
                contentValues2.put("timestamp_ms", Long.valueOf(i90Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(i90Var.e));
                contentValues2.put("payload_encoding", i90Var.c.a.a);
                contentValues2.put("code", i90Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put(ApiProtocol.PARAM_PAYLOAD, z ? bArr4 : new byte[0]);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z) {
                    int iCeil = (int) Math.ceil(bArr4.length / i12);
                    for (int i13 = 1; i13 <= iCeil; i13++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr4, (i13 - 1) * i12, Math.min(i13 * i12, bArr4.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i13));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(i90Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            default:
                Cursor cursor2 = (Cursor) obj;
                xic xicVar3 = (xic) obj5;
                xicVar3.getClass();
                while (true) {
                    Map map = (Map) obj4;
                    if (cursor2.moveToNext()) {
                        String string4 = cursor2.getString(i8);
                        int i14 = cursor2.getInt(1);
                        qn7 qn7Var3 = qn7.REASON_UNKNOWN;
                        if (i14 != 0) {
                            if (i14 == 1) {
                                qn7Var3 = qn7.MESSAGE_TOO_OLD;
                            } else if (i14 == 2) {
                                qn7Var = qn7Var2;
                            } else if (i14 == i6) {
                                qn7Var3 = qn7.PAYLOAD_TOO_BIG;
                            } else if (i14 == i5) {
                                qn7Var3 = qn7.MAX_RETRIES_REACHED;
                            } else if (i14 == i4) {
                                qn7Var3 = qn7.INVALID_PAYLOD;
                            } else if (i14 == i3) {
                                qn7Var3 = qn7.SERVER_ERROR;
                            } else {
                                n1g.h("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i14));
                            }
                            qn7Var = qn7Var3;
                        } else {
                            qn7Var = qn7Var3;
                        }
                        long j2 = cursor2.getLong(2);
                        if (!map.containsKey(string4)) {
                            map.put(string4, new ArrayList());
                        }
                        ((List) map.get(string4)).add(new rn7(j2, qn7Var));
                        i3 = 6;
                        i4 = 5;
                        i5 = 4;
                        i6 = 3;
                        i8 = 0;
                    } else {
                        Iterator it = map.entrySet().iterator();
                        while (true) {
                            nxc nxcVar = (nxc) obj3;
                            if (!it.hasNext()) {
                                long jA = xicVar3.b.a();
                                SQLiteDatabase sQLiteDatabaseM = xicVar3.m();
                                sQLiteDatabaseM.beginTransaction();
                                try {
                                    jje jjeVar = (jje) xic.n0(sQLiteDatabaseM.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new f00(jA, 26));
                                    sQLiteDatabaseM.setTransactionSuccessful();
                                    sQLiteDatabaseM.endTransaction();
                                    nxcVar.b = jjeVar;
                                    nxcVar.o = new fa6(new bzd(xicVar3.m().compileStatement("PRAGMA page_size").simpleQueryForLong() * xicVar3.m().compileStatement("PRAGMA page_count").simpleQueryForLong(), j90.f.a));
                                    nxcVar.a = (String) xicVar3.X.get();
                                    return new e03((jje) nxcVar.b, Collections.unmodifiableList((ArrayList) nxcVar.c), (fa6) nxcVar.o, (String) nxcVar.a);
                                } catch (Throwable th2) {
                                    sQLiteDatabaseM.endTransaction();
                                    throw th2;
                                }
                            }
                            Map.Entry entry2 = (Map.Entry) it.next();
                            int i15 = wn7.c;
                            new ArrayList();
                            ((ArrayList) nxcVar.c).add(new wn7((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                        }
                    }
                }
        }
    }

    @Override // defpackage.ld8
    public void b(ic8 ic8Var) {
        Bundle bundle = (Bundle) this.c;
        md8 md8Var = (md8) this.b;
        if (bundle == null) {
            md8Var.getClass();
            Bundle bundle2 = Bundle.EMPTY;
        }
        bs6 bs6VarM = md8Var.f.m(ic8Var);
        ResultReceiver resultReceiver = (ResultReceiver) this.o;
        if (resultReceiver != null) {
            bs6VarM.c(new zo5(bs6VarM, 21, resultReceiver), lh4.a);
        }
    }

    @Override // defpackage.m9e
    public void c(j9e j9eVar, int i) {
        o87 o87Var = (o87) this.b;
        int selectedTabPosition = o87Var.getSelectedTabPosition();
        View view = j9eVar.e;
        n87 n87Var = view instanceof n87 ? (n87) view : null;
        p87 p87Var = (p87) this.c;
        if (i > p23.A(p87Var.a)) {
            udd.T(p87.class.getName(), "Keyboard media tabs position wrong, pos:" + i + "|size:" + p87Var.a.size(), new Object[0]);
            return;
        }
        l87 l87Var = (l87) p87Var.a.get(i);
        Context context = ((ViewPager2) this.o).getContext();
        sz9 sz9Var = new sz9(String.valueOf(l87Var.c), i == selectedTabPosition ? 1 : 2, 56, context.getString(l87Var.a));
        if (n87Var != null) {
            n87Var.setTabItem(sz9Var);
            return;
        }
        n87 n87Var2 = new n87(o87Var.getContext());
        n87Var2.setTabItem(sz9Var);
        j9eVar.e = n87Var2;
        l9e l9eVar = j9eVar.g;
        if (l9eVar != null) {
            l9eVar.e();
        }
    }

    @Override // defpackage.ou9
    public void d(at9 at9Var) {
        st7 st7Var = (st7) this.b;
        st7Var.getClass();
        st7.a();
        if (!at9Var.h()) {
            Map map = st7Var.a;
            ev7 ev7Var = (ev7) this.c;
            pt7 pt7VarB = (pt7) map.get(ev7Var);
            if (pt7VarB == null) {
                pt7VarB = st7Var.b((Context) this.o, ev7Var, false, false);
            }
            at9Var.c(pt7VarB.b);
        }
        at9Var.b();
    }

    @Override // defpackage.dwf
    public void e(Throwable th) {
        FrgContactAvatar frgContactAvatar = (FrgContactAvatar) this.b;
        frgContactAvatar.getClass();
        ZoomableDraweeView zoomableDraweeView = (ZoomableDraweeView) this.c;
        zoomableDraweeView.setZoomEnabled(false);
        frgContactAvatar.M1 = true;
        if (th != null && th.getMessage() != null && th.getMessage().contains("404")) {
            zoomableDraweeView.setVisibility(8);
            ((SlideOutLayout) this.o).findViewById(yqb.frg_unknown_attach__deleted_view).setVisibility(0);
        } else if (((kdf) ((aq) ((o2a) vl.b()).getAccessor().c(aq.class))).c()) {
            vl vlVar = vl.o;
            a06.H(1, vlVar, vlVar.getString(cic.F));
        }
    }

    @Override // defpackage.m48
    public void f(nn6 nn6Var, int i) {
        o48 o48Var = (o48) this.b;
        o48Var.getClass();
        nn6Var.p0(o48Var.c, i, ((v1d) this.c).b(), (Bundle) this.o);
    }

    @Override // defpackage.x4e
    public void g(cb0 cb0Var) {
        io9 io9Var;
        ea6 ea6Var = (ea6) this.b;
        ea6Var.getClass();
        Objects.toString(cb0Var);
        boolean z = ((hu1) this.c).p().g() == 0;
        k3b k3bVar = (k3b) ea6Var.b;
        f3b f3bVar = k3bVar.o;
        Size size = ((y4e) this.o).b;
        f3bVar.getClass();
        Objects.toString(cb0Var);
        Objects.toString(size);
        f3bVar.b = cb0Var.a;
        f3bVar.c = cb0Var.b;
        int i = cb0Var.c;
        f3bVar.e = i;
        f3bVar.a = size;
        f3bVar.f = z;
        f3bVar.g = cb0Var.d;
        f3bVar.d = cb0Var.e;
        if (i == -1 || ((io9Var = k3bVar.b) != null && (io9Var instanceof c5e))) {
            k3bVar.w0 = true;
        } else {
            k3bVar.w0 = false;
        }
        k3bVar.b();
    }

    @Override // defpackage.r3e
    public Object get() {
        mm7 mm7Var = (mm7) this.b;
        mm7Var.getClass();
        return new wf6((ua6) ((t97) this.c).getValue(), mm7Var, (Context) this.o);
    }

    public void h() {
        e3b e3bVar;
        AtomicReference atomicReference = ((k3b) ((ea6) this.b).b).y0;
        while (true) {
            e3bVar = (e3b) this.c;
            if (atomicReference.compareAndSet(e3bVar, null)) {
                e3bVar.b(j3b.a);
                break;
            } else if (atomicReference.get() != e3bVar) {
                break;
            }
        }
        j36 j36Var = e3bVar.e;
        if (j36Var != null) {
            j36Var.cancel(false);
            e3bVar.e = null;
        }
        ((hu1) this.o).f().r(e3bVar);
    }

    @Override // defpackage.e21
    public void i(q7 q7Var) {
        f21 f21Var = (f21) this.b;
        f21Var.getClass();
        e01 e01Var = ((zz0) this.c).Q0;
        if (e01Var != null) {
            l31 l31Var = (l31) ((List) this.o).get(q7Var.getId());
            k77[] k77VarArr = CallBottomPanelWidget.w0;
            ((CallBottomPanelWidget) ((lv1) e01Var).b).m0().r().j(l31Var.b());
        }
        zq3 zq3Var = f21Var.a;
        if (zq3Var != null) {
            zq3Var.dismiss();
        }
        f21Var.a = null;
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        ((hya) obj).q(((fza) ((yd3) this.b).a).c.a, ((fza) ((yd3) this.c).a).c.a, ((Integer) this.o).intValue());
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) throws Throwable {
        Object obj = this.o;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (this.a) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                b00 b00Var = (b00) obj3;
                b00Var.getClass();
                Locale locale = Locale.ENGLISH;
                String strI = wn6.i("preview_", ((o10) obj2).q, "_.png");
                mg5 mg5Var = (mg5) b00Var.c;
                mg5Var.getClass();
                File fileG = mg5.g(mg5Var.b(), "previewVideoCache");
                if (!lp.n(fileG)) {
                    if (ihdVar.h()) {
                        return;
                    }
                    ihdVar.onError(new IllegalStateException("Preview cache directory not exist or can't read"));
                    return;
                }
                File file = new File(fileG, strI);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.close();
                    Uri uriFromFile = Uri.fromFile(file);
                    fr6 fr6VarU = a06.u();
                    fr6VarU.getClass();
                    hy5 hy5Var = new hy5(5, uriFromFile);
                    fr6VarU.f.m(hy5Var);
                    fr6VarU.g.m(hy5Var);
                    fr6VarU.f(tr6.a(uriFromFile), null);
                    if (ihdVar.h()) {
                        return;
                    }
                    ihdVar.a(file);
                    return;
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            default:
                Context context = ((f94) obj3).a;
                int iF = xy6.f(context);
                Bitmap bitmap2 = new vm0(context, (Uri) obj2, null, iF, iF, null).d().a;
                if (bitmap2 == null) {
                    if (ihdVar.h()) {
                        return;
                    }
                    ihdVar.onError(new IllegalStateException("bitmap not decoded"));
                    return;
                }
                Bitmap bitmap3 = new vm0(context, (Uri) obj, null, iF, iF, null).d().a;
                if (bitmap3 == null) {
                    if (ihdVar.h()) {
                        return;
                    }
                    ihdVar.onError(new IllegalStateException("overlayBitmap not decoded"));
                    return;
                }
                int i = xs7.y;
                Canvas canvas = new Canvas(bitmap2);
                float width = bitmap2.getWidth() / bitmap3.getWidth();
                canvas.scale(width, width);
                canvas.drawBitmap(bitmap3, 0.0f, 0.0f, (Paint) null);
                mg5 mg5VarH = ((o2a) vl.b()).h();
                mg5VarH.getClass();
                File fileO = mg5VarH.o(null, "jpg");
                at7.M(fileO.getAbsolutePath(), bitmap2, 100);
                String absolutePath = fileO.getAbsolutePath();
                bitmap2.recycle();
                if (ihdVar.h()) {
                    return;
                }
                ihdVar.a(Uri.fromFile(new File(absolutePath)));
                return;
        }
    }

    @Override // defpackage.y1e
    public n6g o(Object obj) {
        String string;
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.b;
        String str = (String) this.c;
        dzd dzdVar = (dzd) this.o;
        String str2 = (String) obj;
        ea6 ea6VarC = FirebaseMessaging.c(firebaseMessaging.b);
        String strD = firebaseMessaging.d();
        String strG = firebaseMessaging.h.g();
        synchronized (ea6VarC) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = dzd.e;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(ApiProtocol.KEY_TOKEN, str2);
                jSONObject.put("appVersion", strG);
                jSONObject.put("timestamp", jCurrentTimeMillis);
                string = jSONObject.toString();
            } catch (JSONException e) {
                e.toString();
                string = null;
            }
            if (string != null) {
                SharedPreferences.Editor editorEdit = ((SharedPreferences) ea6VarC.b).edit();
                editorEdit.putString(ea6.F(strD, str), string);
                editorEdit.commit();
            }
        }
        if (dzdVar == null || !str2.equals(dzdVar.a)) {
            ih5 ih5Var = firebaseMessaging.a;
            ih5Var.a();
            if ("[DEFAULT]".equals(ih5Var.b)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    ih5Var.a();
                }
                Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
                intent.putExtra(ApiProtocol.KEY_TOKEN, str2);
                new afc(firebaseMessaging.b, 1).E(intent);
            }
        }
        return gwf.o(str2);
    }

    @Override // org.webrtc.StatsObserver
    public void onComplete(StatsReport[] statsReportArr) {
        ih4 ih4Var = (ih4) this.b;
        ih4Var.getClass();
        ArrayList arrayList = new ArrayList();
        for (StatsReport statsReport : statsReportArr) {
            if ("ssrc".equals(statsReport.type)) {
                arrayList.add(statsReport);
            }
        }
        ih4Var.a.post(new co1(ih4Var, statsReportArr, (StatsReport[]) arrayList.toArray(new StatsReport[arrayList.size()]), (ge1) this.c, (jsd) this.o, 4));
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        switch (this.a) {
            case 5:
                bb4 bb4Var = (bb4) this.b;
                bb4Var.getClass();
                bb4Var.e(new wc3(bb4Var, (zq4) this.c, (Map) this.o, sn1Var, 2), new lc(5));
                return "Init GlRenderer";
            case 6:
                ch7 ch7Var = (ch7) this.b;
                oc4 oc4Var = new oc4(1, (vn1) ch7Var);
                Executor executor = (Executor) this.c;
                sn1Var.a(oc4Var, executor);
                xp0 xp0Var = new xp0();
                xp0Var.a = false;
                xp0Var.b = sn1Var;
                ct0.a(ch7Var, xp0Var, executor);
                return "surfaceList[" + ((Collection) this.o) + "]";
            case 7:
            default:
                ((e3b) this.b).getClass();
                fu1 fu1Var = (fu1) this.c;
                wq1 wq1Var = new wq1(sn1Var, fu1Var);
                ((List) this.o).add(wq1Var);
                fu1Var.n(pa2.j(), wq1Var);
                return "waitForCaptureResult";
            case 8:
                pp4 pp4Var = (pp4) this.b;
                pp4Var.getClass();
                pp4Var.e(new wc3(pp4Var, (zq4) this.c, (Map) this.o, sn1Var, 4), new lc(5));
                return "Init GlRenderer";
        }
    }

    public /* synthetic */ xz(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.o = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x01b6 A[Catch: all -> 0x00b5, TryCatch #0 {all -> 0x00b5, CameraAccessException -> 0x02b9, blocks: (B:10:0x008f, B:16:0x009e, B:17:0x00b2, B:21:0x00b8, B:22:0x00be, B:24:0x00c4, B:25:0x00d9, B:26:0x0132, B:28:0x0138, B:29:0x014e, B:31:0x0160, B:33:0x0164, B:34:0x0172, B:35:0x018c, B:37:0x0192, B:39:0x01a0, B:41:0x01a8, B:45:0x01b6, B:47:0x01c8, B:50:0x01e0, B:51:0x01ec, B:53:0x0210, B:61:0x0233, B:57:0x0218, B:59:0x021e, B:60:0x0229, B:62:0x0241, B:63:0x0262, B:65:0x0268, B:66:0x0278, B:71:0x02a8, B:72:0x02af, B:73:0x02b7, B:69:0x0296, B:76:0x02ba, B:77:0x02c0, B:79:0x02c2, B:80:0x02d7), top: B:84:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02c2 A[Catch: all -> 0x00b5, TryCatch #0 {all -> 0x00b5, CameraAccessException -> 0x02b9, blocks: (B:10:0x008f, B:16:0x009e, B:17:0x00b2, B:21:0x00b8, B:22:0x00be, B:24:0x00c4, B:25:0x00d9, B:26:0x0132, B:28:0x0138, B:29:0x014e, B:31:0x0160, B:33:0x0164, B:34:0x0172, B:35:0x018c, B:37:0x0192, B:39:0x01a0, B:41:0x01a8, B:45:0x01b6, B:47:0x01c8, B:50:0x01e0, B:51:0x01ec, B:53:0x0210, B:61:0x0233, B:57:0x0218, B:59:0x021e, B:60:0x0229, B:62:0x0241, B:63:0x0262, B:65:0x0268, B:66:0x0278, B:71:0x02a8, B:72:0x02af, B:73:0x02b7, B:69:0x0296, B:76:0x02ba, B:77:0x02c0, B:79:0x02c2, B:80:0x02d7), top: B:84:0x008f }] */
    @Override // defpackage.au
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.ch7 apply(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz.apply(java.lang.Object):ch7");
    }
}
