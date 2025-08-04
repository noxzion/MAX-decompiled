package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import ru.ok.messages.video.widgets.VideoView;
import ru.ok.utils.widgets.RoundedRectFrameLayout;

/* loaded from: classes2.dex */
public final class bf9 extends v2 implements lf9 {
    public VideoView X;
    public final float[] o;

    public bf9(Context context, float[] fArr) {
        super(context);
        this.o = fArr;
        m(null, zrb.view_raw_video_player);
    }

    @Override // defpackage.lf9
    public final void a(int i, int i2) {
        this.X.d();
    }

    @Override // defpackage.lf9
    public final void b(a9f a9fVar) {
        this.X.a(a9fVar);
    }

    @Override // defpackage.lf9
    public final void d(p7f p7fVar) {
    }

    @Override // defpackage.lf9
    public final BitmapDrawable e() {
        return this.X.getVideoScreenShot();
    }

    @Override // defpackage.v2
    public final void n() {
        float[] fArr = this.o;
        if (fArr != null) {
            ((RoundedRectFrameLayout) ((View) this.c)).setCornersRadii(fArr);
        }
        VideoView videoView = (VideoView) ((View) this.c).findViewById(yqb.view_raw_video_player__v_video);
        this.X = videoView;
        videoView.setOnClickListener(new c14(new eu5(17, this), 0));
        this.X.setOnLongClickListener(new wk0(5, this));
    }

    @Override // defpackage.v2, defpackage.lf9
    public final void release() {
        this.X.b();
    }
}
