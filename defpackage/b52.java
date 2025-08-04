package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.util.Size;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;
import ru.ok.messages.media.trim.FrgTrimVideo;

/* loaded from: classes2.dex */
public final /* synthetic */ class b52 implements of3, r3e, lh7, tn1, bid, m48, vic, l7e {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object o;

    public /* synthetic */ b52(bp5 bp5Var, ws4 ws4Var) {
        this.a = 5;
        this.b = bp5Var;
        this.o = ws4Var;
        this.c = MultiFileUploader.UPLOAD_NEXT_INTERVAL;
    }

    @Override // defpackage.l7e
    public Object a() {
        vxe vxeVar = (vxe) this.b;
        long jA = vxeVar.g.a() + this.c;
        xic xicVar = (xic) vxeVar.c;
        xicVar.getClass();
        xicVar.o(new sq1(jA, (hb0) this.o, 8));
        return null;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        av7 av7Var;
        Object obj2 = this.o;
        long j = this.c;
        Object obj3 = this.b;
        switch (this.a) {
            case 0:
                y52 y52Var = (y52) obj;
                t52 t52Var = (t52) obj3;
                t52Var.getClass();
                y52Var.f0 = (j4a) obj2;
                y52Var.g0 = j;
                y52Var.h0 = ((j2b) t52Var.n).a.m();
                break;
            case 1:
                y52 y52Var2 = (y52) obj;
                t52 t52Var2 = (t52) obj3;
                t52Var2.getClass();
                vo8 vo8Var = (vo8) obj2;
                if (vo8Var != null) {
                    vo8 vo8VarJ = ((to8) t52Var2.s.get()).j(j, y52Var2.k0);
                    if (vo8VarJ == null || vo8Var.o > vo8VarJ.o) {
                        y52Var2.k0 = vo8Var.c;
                        break;
                    }
                } else {
                    y52Var2.k0 = 0L;
                    break;
                }
                break;
            case 2:
            default:
                List list = (List) obj;
                be9 be9Var = (be9) obj3;
                be9Var.getClass();
                udd.p("be9", "Update track for message %d: track length = %d", Long.valueOf(j), Integer.valueOf(list.size()));
                ArrayList arrayList = new ArrayList(list.size());
                Iterator it = list.iterator();
                while (true) {
                    av7 av7Var2 = (av7) obj2;
                    if (!it.hasNext()) {
                        be9Var.o.put(Long.valueOf(j), arrayList);
                        ((af9) ((ge9) be9Var.b)).C(arrayList, av7Var2.k);
                        hm7 hm7Var = be9Var.G0;
                        if (hm7Var.o != -1 && (av7Var = (av7) be9Var.c.get(Long.valueOf(hm7Var.h))) != null) {
                            be9Var.L0.c(av7Var);
                            break;
                        }
                    } else {
                        am3 am3Var = (am3) it.next();
                        zu7 zu7Var = new zu7(am3Var.c);
                        zu7Var.b = am3Var.a;
                        zu7Var.j = am3Var.b;
                        zu7Var.k = av7Var2.k;
                        zu7Var.c = j;
                        zu7Var.l = am3Var.d;
                        arrayList.add(new av7(zu7Var));
                    }
                }
                break;
            case 3:
                gi3 gi3Var = (gi3) obj;
                gi3Var.b = (String) obj3;
                gi3Var.c = (String) obj2;
                gi3Var.e = j;
                break;
        }
    }

    @Override // defpackage.vic
    /* renamed from: apply */
    public Object mo132apply(Object obj) throws SQLException {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        qn7 qn7Var = (qn7) this.o;
        String string = Integer.toString(qn7Var.a);
        String str = (String) this.b;
        boolean zBooleanValue = ((Boolean) xic.n0(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, string}), new lpa(19))).booleanValue();
        long j = this.c;
        int i = qn7Var.a;
        if (zBooleanValue) {
            sQLiteDatabase.execSQL(us8.j(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(i)});
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(i));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        }
        return null;
    }

    @Override // defpackage.m48
    public void f(nn6 nn6Var, int i) {
        o48 o48Var = (o48) this.b;
        o48Var.getClass();
        nn6Var.i(o48Var.c, i, ((l68) this.o).d(true), this.c);
    }

    @Override // defpackage.r3e
    public Object get() {
        t52 t52Var = (t52) this.b;
        long j = this.c;
        i22 i22VarB = t52Var.B(j);
        if (i22VarB == null) {
            udd.q("t52", "changeChatField: chat with id = " + j + " not found");
            return null;
        }
        ((qf3) this.o).accept(i22VarB);
        p62 p62VarZ = t52Var.z(j);
        o62 o62Var = i22VarB.b;
        t52Var.U(j, p62VarZ != null ? new p62(p62VarZ.b, o62Var) : new p62(j, o62Var));
        t52Var.f0(null, new a52(t52Var, j, i22VarB, false));
        ((hz3) ((a04) t52Var.l.get())).b.g(i22VarB.a, o62Var);
        return i22VarB;
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        ((hd) obj).e0((gd) this.b, this.o, this.c);
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) throws Throwable {
        boolean z;
        int i;
        Bitmap frameAtTime;
        FrgTrimVideo frgTrimVideo = (FrgTrimVideo) this.b;
        k93 k93Var = (k93) frgTrimVideo.t1.b;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(vl.o, Uri.parse((String) this.o));
        try {
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            z = true;
        } catch (Exception e) {
            udd.s("ru.ok.messages.media.trim.FrgTrimVideo", "Can't extract video rotation", e);
            z = false;
            i = 0;
        }
        long j = this.c;
        if (z) {
            tf4 tf4VarF = ((o2a) k93Var).f();
            Context contextE0 = frgTrimVideo.e0();
            tf4VarF.getClass();
            Size sizeI = tf4.i(contextE0);
            if (i == 0 || i == 180) {
                sizeI = new Size(sizeI.getHeight(), sizeI.getWidth());
            }
            frameAtTime = mediaMetadataRetriever.getScaledFrameAtTime(j * 1000, 1, sizeI.getWidth(), sizeI.getHeight());
        } else {
            frameAtTime = mediaMetadataRetriever.getFrameAtTime(j * 1000, 1);
        }
        mg5 mg5VarH = ((o2a) k93Var).h();
        mg5VarH.getClass();
        String path = mg5VarH.o(null, null).getPath();
        at7.M(path, frameAtTime, 90);
        ihdVar.a(path);
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        switch (this.a) {
            case 5:
                bp5 bp5Var = (bp5) this.b;
                bp5Var.getClass();
                bp5Var.b.execute(new wo5(bp5Var, sn1Var, (ws4) this.o, this.c, 0));
                return "startFocusAndMetering";
            default:
                ch7 ch7Var = (ch7) this.b;
                ct0.C(ch7Var, sn1Var);
                if (!ch7Var.isDone()) {
                    long j = this.c;
                    ch7Var.c(new m36(((ScheduledExecutorService) this.o).schedule(new l36(sn1Var, ch7Var, j), j, TimeUnit.MILLISECONDS), 0), pa2.j());
                }
                return "TimeoutFuture[" + ch7Var + "]";
        }
    }

    public /* synthetic */ b52(Object obj, long j, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = j;
        this.o = obj2;
    }

    public /* synthetic */ b52(Object obj, Object obj2, long j, int i) {
        this.a = i;
        this.b = obj;
        this.o = obj2;
        this.c = j;
    }
}
