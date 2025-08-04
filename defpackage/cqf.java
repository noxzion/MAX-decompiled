package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes2.dex */
public final class cqf extends FrameLayout {
    public final lv1 a;
    public final bqf b;
    public boolean c;
    public boolean o;
    public qud w0;

    public cqf(Context context) {
        super(context, null);
        lv1 lv1Var = new lv1(context);
        this.a = lv1Var;
        bqf bqfVar = new bqf(context);
        bqfVar.setId(gaa.g);
        bqfVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.b = bqfVar;
        addView((OneMeDraweeView) lv1Var.b);
        addView(bqfVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(defpackage.ktd r8, int r9) throws java.lang.InterruptedException {
        /*
            r7 = this;
            qud r0 = r7.w0
            if (r0 == 0) goto L7
            r0.b(r8)
        L7:
            java.lang.String r0 = r8.Y
            r1 = 0
            lv1 r2 = r7.a
            r3 = 1
            bqf r4 = r7.b
            if (r0 == 0) goto L87
            int r5 = r0.length()
            if (r5 != 0) goto L19
            goto L87
        L19:
            xle r5 = new xle
            r6 = 17
            r5.<init>(r6, r7)
            r4.setOnFirstFrameListener(r5)
            r4.setVisibility(r1)
            r7.c = r3
            int r5 = r0.length()
            if (r5 != 0) goto L33
            r4.c()
        L31:
            r9 = r3
            goto L7a
        L33:
            java.lang.String r5 = r4.a
            if (r5 == 0) goto L3f
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L3f
            r9 = r1
            goto L7a
        L3f:
            r4.b = r3
            r4.a = r0
            one.me.sdk.media.ffmpeg.WebmFactory$Config$Builder r5 = new one.me.sdk.media.ffmpeg.WebmFactory$Config$Builder
            r5.<init>()
            one.me.sdk.media.ffmpeg.WebmFactory$Config$Builder r5 = r5.setAutoStart(r3)
            one.me.sdk.media.ffmpeg.WebmFactory$Config$Builder r5 = r5.setAutoRepeat(r3)
            one.me.sdk.media.ffmpeg.WebmFactory$Way$Url$Builder r6 = new one.me.sdk.media.ffmpeg.WebmFactory$Way$Url$Builder
            r6.<init>()
            one.me.sdk.media.ffmpeg.WebmFactory$Way$Url$Builder r0 = r6.setUrl(r0)
            java.lang.Object r9 = r0.setSize(r9, r9)
            one.me.sdk.media.ffmpeg.WebmFactory$Way$Url$Builder r9 = (one.me.sdk.media.ffmpeg.WebmFactory.Way.Url.Builder) r9
            one.me.sdk.media.ffmpeg.WebmFactory$Way$Url$Builder r9 = r9.setNetworkFetchEnabled(r3)
            one.me.sdk.media.ffmpeg.WebmFactory$Way$Url r9 = r9.build()
            one.me.sdk.media.ffmpeg.WebmFactory$Config$Builder r9 = r5.setWay(r9)
            one.me.sdk.media.ffmpeg.WebmFactory$Config r9 = r9.build()
            one.me.sdk.media.ffmpeg.AnimatedFileDrawable r9 = one.me.sdk.media.ffmpeg.WebmFactory.create(r9)
            r9.addOnNextFrameRenderedListener(r4)
            r4.setImageDrawable(r9)
            goto L31
        L7a:
            r7.c = r1
            if (r9 == 0) goto L83
            boolean r9 = r7.o
            if (r9 != 0) goto L83
            goto L84
        L83:
            r3 = r1
        L84:
            r7.o = r1
            goto L96
        L87:
            r4.c()
            r7 = 8
            r4.setVisibility(r7)
            java.lang.Object r7 = r2.b
            one.me.sdk.uikit.common.views.OneMeDraweeView r7 = (one.me.sdk.uikit.common.views.OneMeDraweeView) r7
            r7.setVisibility(r1)
        L96:
            if (r3 == 0) goto Lab
            java.lang.Object r7 = r2.b
            one.me.sdk.uikit.common.views.OneMeDraweeView r7 = (one.me.sdk.uikit.common.views.OneMeDraweeView) r7
            java.lang.String r8 = r8.o
            tr6 r8 = defpackage.tr6.b(r8)
            int r9 = one.me.sdk.uikit.common.views.OneMeDraweeView.F0
            r9 = 0
            r7.o(r8, r9)
            r7.setVisibility(r1)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cqf.a(ktd, int):void");
    }

    public final void b(er7 er7Var) {
        if (er7Var.a == null) {
            er7Var.a = Collections.newSetFromMap(new WeakHashMap());
        }
        Set set = er7Var.a;
        if (set != null) {
            set.add(this.b);
        }
    }

    public final qud getSizeConfigurator() {
        return this.w0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qud qudVar = this.w0;
        ms msVarA = qudVar != null ? qudVar.a(i, i2) : null;
        if (msVarA != null) {
            i = msVarA.b;
        }
        if (msVarA != null) {
            i2 = msVarA.c;
        }
        super.onMeasure(i, i2);
    }

    public final void setSizeConfigurator(qud qudVar) {
        this.w0 = qudVar;
    }
}
