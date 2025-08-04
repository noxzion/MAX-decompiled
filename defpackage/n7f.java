package defpackage;

import ru.ok.messages.video.widgets.VideoPlayerSeekBarPreview;

/* loaded from: classes2.dex */
public final class n7f extends gt0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ VideoPlayerSeekBarPreview i;

    public /* synthetic */ n7f(VideoPlayerSeekBarPreview videoPlayerSeekBarPreview, int i) {
        this.h = i;
        this.i = videoPlayerSeekBarPreview;
    }

    @Override // defpackage.gt0
    public final void D() {
        switch (this.h) {
            case 0:
                this.i.A0 = null;
                break;
            default:
                VideoPlayerSeekBarPreview videoPlayerSeekBarPreview = this.i;
                videoPlayerSeekBarPreview.c.setVisibility(4);
                videoPlayerSeekBarPreview.c.setAlpha(1.0f);
                videoPlayerSeekBarPreview.B0 = null;
                break;
        }
    }

    @Override // defpackage.gt0
    public void E() {
        switch (this.h) {
            case 0:
                VideoPlayerSeekBarPreview videoPlayerSeekBarPreview = this.i;
                videoPlayerSeekBarPreview.c.setVisibility(0);
                videoPlayerSeekBarPreview.c.setAlpha(0.0f);
                break;
        }
    }
}
