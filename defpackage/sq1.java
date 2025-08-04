package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.camera2.TotalCaptureResult;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.apache.commons.logging.LogFactory;
import ru.ok.messages.media.trim.FrgTrimVideo;
import ru.ok.messages.media.trim.rangeSeekBar.RangeSeekBarView;
import ru.ok.messages.video.widgets.VideoPlayerSeekBarPreview;

/* loaded from: classes.dex */
public final /* synthetic */ class sq1 implements tn1, bid, kh7, of3, m48, le8, ou9, yx7, vic, h73 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sq1(long j, Object obj, int i) {
        this.a = i;
        this.b = j;
        this.c = obj;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        long j = this.b;
        Object obj2 = this.c;
        switch (this.a) {
            case 3:
                udd.p("cl7", "validateThumbnailUri: id = %d, result = %s, uri = %s", Long.valueOf(j), (Boolean) obj, (String) obj2);
                break;
            default:
                int i = VideoPlayerSeekBarPreview.I0;
                VideoPlayerSeekBarPreview videoPlayerSeekBarPreview = (VideoPlayerSeekBarPreview) obj2;
                videoPlayerSeekBarPreview.getClass();
                Locale locale = Locale.ENGLISH;
                udd.s("ru.ok.messages.video.widgets.VideoPlayerSeekBarPreview", "Can't extract frame millis = " + j, (Throwable) obj);
                tic.b(videoPlayerSeekBarPreview.y0);
                videoPlayerSeekBarPreview.c.a(false);
                break;
        }
    }

    @Override // defpackage.vic
    /* renamed from: apply */
    public Object mo132apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        hb0 hb0Var = (hb0) this.c;
        String str = hb0Var.a;
        t3b t3bVar = hb0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(w3b.a(t3bVar))}) < 1) {
            contentValues.put("backend_name", hb0Var.a);
            contentValues.put(LogFactory.PRIORITY_KEY, Integer.valueOf(w3b.a(t3bVar)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // defpackage.h73
    public void b(x63 x63Var) {
        bye byeVar = (bye) this.c;
        long j = this.b;
        byeVar.getClass();
        udd.q("bye", "removeUploadWithAttachId: attachId=" + j);
        synchronized (byeVar) {
            byeVar.a.b(j).e(((zxe) byeVar.b.getValue()).b(j)).a();
        }
        if (x63Var.h()) {
            return;
        }
        x63Var.b();
    }

    @Override // defpackage.yx7
    public void c(ex7 ex7Var) {
        xx xxVar;
        q8c q8cVar = (q8c) this.c;
        u2f u2fVar = q8cVar.e;
        if (u2fVar == null || (xxVar = ((jj0) u2fVar).f) == null) {
            if (ex7Var.h()) {
                return;
            }
            ex7Var.onError(new IllegalStateException("Video content or collage is null"));
        } else {
            ur6 ur6VarD = ur6.d(Uri.parse((String) xxVar.Y));
            ur6VarD.l = new ez5(q8cVar.e, this.b);
            g0 g0VarA = q8cVar.f.a(ur6VarD.a(), null);
            q8cVar.h = g0VarA;
            g0VarA.m(new p8c(ex7Var), xn1.a);
        }
    }

    @Override // defpackage.ou9
    public void d(at9 at9Var) throws SecurityException, IllegalArgumentException {
        Bitmap bitmapCreateScaledBitmap;
        int i = 0;
        while (true) {
            float f = i;
            RangeSeekBarView rangeSeekBarView = (RangeSeekBarView) this.c;
            if (f >= rangeSeekBarView.Q0 + 2.0f || at9Var.h()) {
                break;
            }
            long j = (i * rangeSeekBarView.R0) + this.b;
            if (rangeSeekBarView.K0.get(j) == null) {
                FrgTrimVideo frgTrimVideo = rangeSeekBarView.M0;
                int i2 = rangeSeekBarView.P0;
                if (frgTrimVideo.F1 == null) {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    frgTrimVideo.F1 = mediaMetadataRetriever;
                    mediaMetadataRetriever.setDataSource(frgTrimVideo.e0(), frgTrimVideo.H1);
                }
                Bitmap frameAtTime = frgTrimVideo.F1.getFrameAtTime(TimeUnit.MILLISECONDS.toMicros(j), 2);
                if (frameAtTime == null) {
                    bitmapCreateScaledBitmap = null;
                } else {
                    int iMin = Math.min(frameAtTime.getWidth(), frameAtTime.getHeight());
                    int width = (frameAtTime.getWidth() - iMin) / 2;
                    int height = (frameAtTime.getHeight() - iMin) / 2;
                    Rect rect = new Rect(width, height, width + iMin, iMin + height);
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(Bitmap.createBitmap(frameAtTime, rect.left, rect.top, rect.width(), rect.height()), i2, i2, true);
                }
                if (bitmapCreateScaledBitmap != null) {
                    at9Var.c(new yia(Long.valueOf(j), bitmapCreateScaledBitmap));
                }
            }
            i++;
        }
        at9Var.b();
    }

    @Override // defpackage.m48
    public void f(nn6 nn6Var, int i) {
        nn6Var.X(((o48) this.c).c, i, this.b);
    }

    @Override // defpackage.le8
    public Object h(cd8 cd8Var, ic8 ic8Var, int i) {
        return cd8Var.q(ic8Var, ws6.n((l68) this.c), 0, this.b);
    }

    @Override // defpackage.kh7
    public void invoke(Object obj) {
        p98 p98Var;
        n35 n35Var = (n35) obj;
        n35Var.getClass();
        n35.u();
        Object obj2 = this.c;
        udd.p("n35", "videoDebugListener.onRenderedFirstFrame: output = %s renderTimeMs = %d", obj2 != null ? obj2.toString() : "", Long.valueOf(this.b));
        al7 al7Var = n35Var.Y;
        if (al7Var == null || (p98Var = al7Var.e) == null) {
            return;
        }
        p98Var.i0();
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) {
        bd2 bd2Var = (bd2) this.c;
        vo8 vo8VarQ = bd2Var.r.q(this.b);
        if (vo8VarQ != null) {
            bd2Var.t.e(vo8VarQ);
            rp8 rp8Var = bd2Var.u;
            rp8Var.getClass();
            ihdVar.a(rp8.a(rp8Var, vo8VarQ));
        }
    }

    @Override // defpackage.tn1
    public String z(final sn1 sn1Var) {
        zq1 zq1Var = (zq1) this.c;
        zq1Var.getClass();
        final long j = this.b;
        zq1Var.p(new yq1() { // from class: tq1
            @Override // defpackage.yq1
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                if (!zq1.x(totalCaptureResult, j)) {
                    return false;
                }
                sn1Var.b(null);
                return true;
            }
        });
        return "waitForSessionUpdateId:" + j;
    }

    public /* synthetic */ sq1(fd fdVar, Object obj, long j) {
        this.a = 2;
        this.c = obj;
        this.b = j;
    }

    public /* synthetic */ sq1(Object obj, long j, int i) {
        this.a = i;
        this.c = obj;
        this.b = j;
    }
}
