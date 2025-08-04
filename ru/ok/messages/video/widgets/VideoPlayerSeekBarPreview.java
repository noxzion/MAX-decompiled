package ru.ok.messages.video.widgets;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.are;
import defpackage.at7;
import defpackage.ax7;
import defpackage.bx7;
import defpackage.c97;
import defpackage.cnc;
import defpackage.d8;
import defpackage.de;
import defpackage.dh4;
import defpackage.dhe;
import defpackage.f5;
import defpackage.fja;
import defpackage.fx7;
import defpackage.g0;
import defpackage.g15;
import defpackage.hx7;
import defpackage.hy5;
import defpackage.j67;
import defpackage.jj0;
import defpackage.jk0;
import defpackage.kk7;
import defpackage.mbe;
import defpackage.ms9;
import defpackage.mze;
import defpackage.n73;
import defpackage.n7f;
import defpackage.nbe;
import defpackage.nu9;
import defpackage.nx7;
import defpackage.o2a;
import defpackage.of3;
import defpackage.ot9;
import defpackage.ps9;
import defpackage.q8c;
import defpackage.qe4;
import defpackage.r7e;
import defpackage.sq1;
import defpackage.tf4;
import defpackage.tg;
import defpackage.tic;
import defpackage.u2f;
import defpackage.udd;
import defpackage.ur6;
import defpackage.vl;
import defpackage.vx7;
import defpackage.wce;
import defpackage.x34;
import defpackage.xhe;
import defpackage.xx;
import defpackage.xy6;
import defpackage.yqb;
import defpackage.yy5;
import defpackage.z3d;
import defpackage.zg4;
import defpackage.zrb;
import defpackage.zy5;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import ru.ok.messages.video.widgets.VideoFramePreview;
import ru.ok.messages.video.widgets.VideoPlayerSeekBarPreview;

/* loaded from: classes2.dex */
public class VideoPlayerSeekBarPreview extends LinearLayout implements SeekBar.OnSeekBarChangeListener, xhe {
    public static final /* synthetic */ int I0 = 0;
    public qe4 A0;
    public qe4 B0;
    public final int C0;
    public final int D0;
    public long E0;
    public long F0;
    public int G0;
    public int H0;
    public final HashSet a;
    public final VideoPlayerSeekBar b;
    public final VideoFramePreview c;
    public final zy5 o;
    public final tg w0;
    public bx7 x0;
    public c97 y0;
    public u2f z0;

    public VideoPlayerSeekBarPreview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new HashSet();
        zg4.b();
        this.C0 = dh4.b((int) 120.0f);
        this.D0 = dh4.b((int) 146.0f);
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        View viewInflate = View.inflate(context, zrb.view_video_player_seekbar_preview, this);
        this.c = (VideoFramePreview) viewInflate.findViewById(yqb.video_frame_preview);
        VideoPlayerSeekBar videoPlayerSeekBar = (VideoPlayerSeekBar) viewInflate.findViewById(yqb.video_player_seek_bar);
        this.b = videoPlayerSeekBar;
        videoPlayerSeekBar.setOnSeekBarChangeListener(this);
        this.w0 = ((o2a) vl.b()).c();
        yy5 yy5Var = (yy5) ((o2a) vl.b()).getAccessor().c(yy5.class);
        yy5Var.getClass();
        this.o = new zy5((mbe) yy5Var.d.getValue(), (g15) yy5Var.b.getValue(), yy5Var.a, (tf4) yy5Var.c.getValue());
        c();
    }

    public final void a() {
        qe4 qe4Var = this.A0;
        VideoFramePreview videoFramePreview = this.c;
        if (qe4Var != null) {
            qe4Var.r();
            this.A0 = null;
            videoFramePreview.setVisibility(4);
            videoFramePreview.setAlpha(1.0f);
        }
        if (videoFramePreview.getVisibility() == 0 && this.B0 == null) {
            qe4 qe4VarG = this.w0.g(videoFramePreview);
            qe4VarG.F(new n7f(this, 1));
            this.B0 = qe4VarG;
        }
    }

    @Override // defpackage.xhe
    public final void c() {
        Context context = getContext();
        r7e r7eVar = wce.a0;
        wce wceVarE = fja.E(context);
        int i = wceVarE.w;
        VideoPlayerSeekBar videoPlayerSeekBar = this.b;
        videoPlayerSeekBar.setProgressColor(i);
        videoPlayerSeekBar.setThumbColor(wceVarE.w);
        this.c.c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tic.b(this.x0);
        tic.b(this.y0);
        qe4 qe4Var = this.A0;
        if (qe4Var != null) {
            qe4Var.r();
        }
        qe4 qe4Var2 = this.B0;
        if (qe4Var2 != null) {
            qe4Var2.r();
        }
        zy5 zy5Var = this.o;
        kk7 kk7Var = zy5Var.h;
        if (kk7Var != null) {
            tic.b(kk7Var.g);
            try {
                kk7Var.h.release();
            } catch (Throwable th) {
                udd.s("kk7", "fail to release", th);
            }
            kk7Var.j = 0L;
            List<Bitmap> list = (List) kk7Var.f.A();
            if (list != null) {
                for (Bitmap bitmap : list) {
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
        }
        q8c q8cVar = zy5Var.i;
        if (q8cVar != null) {
            g0 g0Var = q8cVar.g;
            if (g0Var != null) {
                g0Var.a();
                q8cVar.g = null;
            }
            g0 g0Var2 = q8cVar.h;
            if (g0Var2 != null) {
                g0Var2.a();
                q8cVar.h = null;
            }
        }
        this.a.clear();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        float fMin;
        ax7 nx7Var;
        final int i2 = 1;
        final int i3 = 0;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((SeekBar.OnSeekBarChangeListener) it.next()).onProgressChanged(seekBar, i, z);
        }
        if (z && this.z0 == null) {
            return;
        }
        if (!z) {
            a();
            return;
        }
        long j = i;
        if (this.z0 == null) {
            return;
        }
        zy5 zy5Var = this.o;
        if (zy5Var.b() && (((jj0) this.z0).a == 0 || Math.abs(this.E0 - j) > ((jj0) this.z0).a * 0.01d)) {
            if (tic.c(this.y0)) {
                nu9 nu9VarN = ms9.u(1000L, TimeUnit.MILLISECONDS, cnc.a()).n(de.a());
                c97 c97Var = new c97(new of3(this) { // from class: m7f
                    public final /* synthetic */ VideoPlayerSeekBarPreview b;

                    {
                        this.b = this;
                    }

                    @Override // defpackage.of3
                    public final void accept(Object obj) {
                        VideoPlayerSeekBarPreview videoPlayerSeekBarPreview = this.b;
                        switch (i3) {
                            case 0:
                                int i4 = VideoPlayerSeekBarPreview.I0;
                                videoPlayerSeekBarPreview.getClass();
                                if (System.currentTimeMillis() - videoPlayerSeekBarPreview.F0 > 1000) {
                                    videoPlayerSeekBarPreview.c.a(true);
                                    break;
                                }
                                break;
                            default:
                                int i5 = VideoPlayerSeekBarPreview.I0;
                                videoPlayerSeekBarPreview.getClass();
                                videoPlayerSeekBarPreview.F0 = System.currentTimeMillis();
                                tic.b(videoPlayerSeekBarPreview.y0);
                                VideoFramePreview videoFramePreview = videoPlayerSeekBarPreview.c;
                                videoFramePreview.w0.setImageBitmap((Bitmap) obj);
                                videoFramePreview.a(false);
                                break;
                        }
                    }
                }, new are(26), z3d.i);
                nu9VarN.a(c97Var);
                this.y0 = c97Var;
            }
            tic.b(this.x0);
            u2f u2fVar = zy5Var.e;
            if (u2fVar == null) {
                udd.s("zy5", "You should call setVideoContent before extractFrame!", null);
                nx7Var = hx7.a;
            } else {
                Uri uriL = ((jj0) u2fVar).l();
                int i4 = mze.a;
                String scheme = uriL.getScheme();
                if (TextUtils.isEmpty(scheme) || "file".equals(scheme)) {
                    kk7 kk7Var = zy5Var.h;
                    int iMin = Math.min(kk7Var.i - 1, (int) Math.floor(j / (kk7Var.j / kk7Var.i)));
                    jk0 jk0Var = kk7Var.f;
                    x34 x34Var = new x34(iMin, 3);
                    jk0Var.getClass();
                    nx7Var = new nx7(new ot9(new ps9(jk0Var, x34Var, 1)), new x34(iMin, 4), 0);
                } else {
                    q8c q8cVar = zy5Var.i;
                    g0 g0Var = q8cVar.h;
                    if (g0Var != null) {
                        g0Var.a();
                        q8cVar.h = null;
                    }
                    nx7Var = new fx7(new sq1(q8cVar, j, 7));
                }
            }
            vx7 vx7VarF = nx7Var.f(de.a());
            bx7 bx7Var = new bx7(new of3(this) { // from class: m7f
                public final /* synthetic */ VideoPlayerSeekBarPreview b;

                {
                    this.b = this;
                }

                @Override // defpackage.of3
                public final void accept(Object obj) {
                    VideoPlayerSeekBarPreview videoPlayerSeekBarPreview = this.b;
                    switch (i2) {
                        case 0:
                            int i42 = VideoPlayerSeekBarPreview.I0;
                            videoPlayerSeekBarPreview.getClass();
                            if (System.currentTimeMillis() - videoPlayerSeekBarPreview.F0 > 1000) {
                                videoPlayerSeekBarPreview.c.a(true);
                                break;
                            }
                            break;
                        default:
                            int i5 = VideoPlayerSeekBarPreview.I0;
                            videoPlayerSeekBarPreview.getClass();
                            videoPlayerSeekBarPreview.F0 = System.currentTimeMillis();
                            tic.b(videoPlayerSeekBarPreview.y0);
                            VideoFramePreview videoFramePreview = videoPlayerSeekBarPreview.c;
                            videoFramePreview.w0.setImageBitmap((Bitmap) obj);
                            videoFramePreview.a(false);
                            break;
                    }
                }
            }, new sq1(this, j, 10), new f5(23, this));
            vx7VarF.a(bx7Var);
            this.x0 = bx7Var;
            this.E0 = j;
        }
        qe4 qe4Var = this.B0;
        VideoFramePreview videoFramePreview = this.c;
        if (qe4Var != null) {
            qe4Var.r();
            this.B0 = null;
            videoFramePreview.setVisibility(0);
            videoFramePreview.setAlpha(1.0f);
        }
        if (videoFramePreview.getVisibility() != 0 && this.A0 == null) {
            videoFramePreview.setAlpha(0.0f);
            qe4 qe4VarJ = this.w0.j(videoFramePreview);
            qe4VarJ.F(new n7f(this, 0));
            this.A0 = qe4VarJ;
        }
        AppCompatTextView appCompatTextView = videoFramePreview.x0;
        String[] strArr = dhe.b;
        appCompatTextView.setText(d8.a(j));
        boolean zW = xy6.w(this);
        VideoPlayerSeekBar videoPlayerSeekBar = this.b;
        if (zW) {
            fMin = Math.min(-this.G0, Math.max((videoFramePreview.getWidth() - this.H0) - videoPlayerSeekBar.getWidth(), (videoFramePreview.getWidth() / 2.0f) + ((videoPlayerSeekBar.getThumbOffset() + (getPaddingLeft() + videoPlayerSeekBar.getThumb().getBounds().centerX())) - videoPlayerSeekBar.getWidth())));
        } else {
            fMin = Math.min((videoPlayerSeekBar.getWidth() + this.H0) - videoFramePreview.getWidth(), Math.max(this.G0, (videoPlayerSeekBar.getThumbOffset() + (getPaddingLeft() + videoPlayerSeekBar.getThumb().getBounds().centerX())) - (videoFramePreview.getWidth() / 2.0f)));
        }
        videoFramePreview.setTranslationX(fMin);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((SeekBar.OnSeekBarChangeListener) it.next()).onStartTrackingTouch(seekBar);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((SeekBar.OnSeekBarChangeListener) it.next()).onStopTrackingTouch(seekBar);
        }
        if (this.z0 == null) {
            return;
        }
        a();
    }

    public void setSecondaryProgress(long j) {
        this.b.setSecondaryProgress((int) j);
    }

    public void setVideoContent(u2f u2fVar) {
        int i;
        if (u2fVar.equals(this.z0)) {
            return;
        }
        this.z0 = u2fVar;
        int width = u2fVar.getWidth();
        int height = u2fVar.getHeight();
        int i2 = this.C0;
        if (width <= 0 || height <= 0) {
            i = i2;
        } else if (width < height) {
            int[] iArrS = at7.s(i2, i2, width, height);
            i2 = iArrS[0];
            i = iArrS[1];
        } else {
            int i3 = this.D0;
            int[] iArrS2 = at7.s(i3, i3, width, height);
            i2 = iArrS2[0];
            i = iArrS2[1];
        }
        VideoFramePreview videoFramePreview = this.c;
        ViewGroup.LayoutParams layoutParams = videoFramePreview.getLayoutParams();
        layoutParams.width = i2;
        layoutParams.height = i;
        videoFramePreview.setLayoutParams(layoutParams);
        zy5 zy5Var = this.o;
        zy5Var.a(u2fVar, i2, i);
        if (!zy5Var.b()) {
            videoFramePreview.setPreviewEnabled(false);
            videoFramePreview.a(false);
            return;
        }
        videoFramePreview.setPreviewEnabled(true);
        if (zy5Var.e == null) {
            udd.s("zy5", "You should call setVideoContent before prepare!", null);
            return;
        }
        if (zy5Var.b()) {
            Uri uriL = ((jj0) zy5Var.e).l();
            int i4 = mze.a;
            String scheme = uriL.getScheme();
            if (!TextUtils.isEmpty(scheme) && !"file".equals(scheme)) {
                q8c q8cVar = zy5Var.i;
                u2f u2fVar2 = q8cVar.e;
                if (u2fVar2 == null) {
                    udd.s("q8c", "You should call setVideoContent before prepare!", null);
                    return;
                }
                xx xxVar = ((jj0) u2fVar2).f;
                if (xxVar == null) {
                    udd.s("q8c", "Video collage is null", null);
                    return;
                } else {
                    q8cVar.g = q8cVar.f.f(ur6.d(Uri.parse((String) xxVar.Y)).a(), null);
                    return;
                }
            }
            kk7 kk7Var = zy5Var.h;
            if (kk7Var.e == null) {
                udd.s("kk7", "You should call setVideoContent before prepare!", null);
                return;
            }
            n73 n73Var = new n73(2, new hy5(9, kk7Var));
            mbe mbeVar = kk7Var.a;
            mbeVar.getClass();
            nbe nbeVar = (nbe) mbeVar;
            nu9 nu9VarN = n73Var.r(nbeVar.a()).n(nbeVar.b());
            jk0 jk0Var = kk7Var.f;
            Objects.requireNonNull(jk0Var);
            c97 c97Var = new c97(new hy5(10, jk0Var), new j67(1), z3d.i);
            nu9VarN.a(c97Var);
            kk7Var.g = c97Var;
        }
    }
}
