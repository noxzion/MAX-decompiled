package ru.ok.messages.media.attaches;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.a24;
import defpackage.at7;
import defpackage.eaf;
import defpackage.f5;
import defpackage.fja;
import defpackage.gq3;
import defpackage.jlc;
import defpackage.k93;
import defpackage.km4;
import defpackage.ln8;
import defpackage.mn8;
import defpackage.o2a;
import defpackage.pa9;
import defpackage.pgc;
import defpackage.phc;
import defpackage.qa9;
import defpackage.r7e;
import defpackage.re3;
import defpackage.u10;
import defpackage.vl;
import defpackage.wc5;
import defpackage.wce;
import defpackage.y66;
import defpackage.yqb;
import defpackage.zg4;
import defpackage.zhc;
import defpackage.zrb;
import java.util.Arrays;
import java.util.WeakHashMap;
import ru.ok.messages.media.attaches.FileAttachView;

/* loaded from: classes2.dex */
public class FileAttachView extends ConstraintLayout implements pa9 {
    public static final Typeface b1 = Typeface.create("sans-serif", 0);
    public static final Typeface c1 = Typeface.create("sans-serif", 1);
    public final k93 K0;
    public final zg4 L0;
    public MessageAttachmentsLayout M0;
    public final ViewStub N0;
    public final ViewStub O0;
    public final AppCompatTextView P0;
    public final AppCompatTextView Q0;
    public final AppCompatTextView R0;
    public final AppCompatImageView S0;
    public final AppCompatImageView T0;
    public final DraweeViewWithSensitiveWarningIcon U0;
    public final SimpleDraweeView V0;
    public final AppCompatTextView W0;
    public final AppCompatImageView X0;
    public qa9 Y0;
    public final wce Z0;
    public final Barrier a1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileAttachView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        final int i = 1;
        final int i2 = 0;
        this.K0 = vl.b();
        getContext();
        this.L0 = zg4.b();
        ((o2a) this.K0).d();
        ((o2a) this.K0).n().getClass();
        Context context2 = getContext();
        r7e r7eVar = wce.a0;
        this.Z0 = fja.E(context2);
        ((o2a) this.K0).p().getClass();
        ViewStub viewStub = new ViewStub(getContext());
        this.N0 = viewStub;
        viewStub.setId(yqb.view_file_attach__attachments);
        this.N0.setInflatedId(yqb.view_file_attach__attachments);
        this.N0.setLayoutResource(zrb.ll_view_file_attach__message_attachments_layout_view);
        re3 re3Var = new re3(-2, -2);
        re3Var.i = 0;
        re3Var.t = 0;
        re3Var.v = 0;
        int i3 = this.L0.i;
        ((ViewGroup.MarginLayoutParams) re3Var).rightMargin = i3;
        ((ViewGroup.MarginLayoutParams) re3Var).leftMargin = i3;
        re3Var.W = true;
        addView(this.N0, re3Var);
        this.O0 = new ViewStub(getContext());
        re3 re3Var2 = new re3(-2, -2);
        this.O0.setId(yqb.view_file_attach__sticker);
        this.O0.setInflatedId(yqb.view_file_attach__sticker);
        this.O0.setLayoutResource(zrb.ll_view_file_attach__sticker_view);
        re3Var2.i = 0;
        re3Var2.t = 0;
        re3Var2.v = 0;
        addView(this.O0, re3Var2);
        Barrier barrier = new Barrier(getContext());
        this.a1 = barrier;
        barrier.setId(yqb.view_file_attach__big_preview_barrier);
        this.a1.setType(3);
        this.a1.setReferencedIds(new int[]{yqb.view_file_attach__attachments, yqb.view_file_attach__sticker});
        addView(this.a1, new re3(-2, -2));
        int i4 = this.L0.u;
        re3 re3Var3 = new re3(i4, i4);
        re3Var3.j = yqb.view_file_attach__big_preview_barrier;
        re3Var3.l = 0;
        re3Var3.t = 0;
        re3Var3.setMarginStart(this.L0.i);
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getContext());
        this.V0 = simpleDraweeView;
        simpleDraweeView.setId(yqb.view_file_attach__iv_bg);
        y66 y66Var = (y66) this.V0.getHierarchy();
        float f = this.L0.j;
        pgc pgcVar = new pgc();
        float[] fArr = new float[8];
        pgcVar.c = fArr;
        Arrays.fill(fArr, f);
        y66Var.n(pgcVar);
        this.V0.setClickable(false);
        addView(this.V0, re3Var3);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
        this.W0 = appCompatTextView;
        appCompatTextView.setGravity(17);
        this.W0.setTypeface(c1);
        this.W0.setTextSize(0, this.L0.H);
        this.W0.setTextColor(this.Z0.s);
        AppCompatTextView appCompatTextView2 = this.W0;
        int i5 = this.L0.b;
        appCompatTextView2.setPadding(i5, i5, i5, i5);
        this.W0.setMaxLines(1);
        AppCompatTextView appCompatTextView3 = this.W0;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.MIDDLE;
        appCompatTextView3.setEllipsize(truncateAt);
        this.W0.setAllCaps(true);
        re3 re3Var4 = new re3(0, 0);
        int i6 = yqb.view_file_attach__iv_bg;
        re3Var4.i = i6;
        re3Var4.t = i6;
        re3Var4.v = i6;
        re3Var4.l = i6;
        addView(this.W0, re3Var4);
        AppCompatImageView appCompatImageView = new AppCompatImageView(getContext(), null);
        this.X0 = appCompatImageView;
        appCompatImageView.setImageDrawable(gq3.b(getContext(), zhc.f0));
        re3 re3Var5 = new re3(-2, -2);
        int i7 = yqb.view_file_attach__iv_bg;
        re3Var5.i = i7;
        re3Var5.t = i7;
        re3Var5.v = i7;
        re3Var5.l = i7;
        addView(this.X0, re3Var5);
        DraweeViewWithSensitiveWarningIcon draweeViewWithSensitiveWarningIcon = new DraweeViewWithSensitiveWarningIcon(getContext(), null, 6);
        this.U0 = draweeViewWithSensitiveWarningIcon;
        ((y66) draweeViewWithSensitiveWarningIcon.getHierarchy()).h(jlc.g);
        y66 y66Var2 = (y66) this.U0.getHierarchy();
        float f2 = this.L0.f;
        pgc pgcVar2 = new pgc();
        float[] fArr2 = new float[8];
        pgcVar2.c = fArr2;
        Arrays.fill(fArr2, f2);
        y66Var2.n(pgcVar2);
        this.U0.setClickable(false);
        re3 re3Var6 = new re3(0, 0);
        int i8 = yqb.view_file_attach__iv_bg;
        re3Var6.i = i8;
        re3Var6.t = i8;
        re3Var6.v = i8;
        re3Var6.l = i8;
        addView(this.U0, re3Var6);
        AppCompatImageView appCompatImageView2 = new AppCompatImageView(getContext(), null);
        this.T0 = appCompatImageView2;
        appCompatImageView2.setScaleType(ImageView.ScaleType.CENTER);
        re3 re3Var7 = new re3(-2, -2);
        int i9 = yqb.view_file_attach__iv_bg;
        re3Var7.i = i9;
        re3Var7.t = i9;
        re3Var7.v = i9;
        re3Var7.l = i9;
        a24.Z(this.T0, 800L, new View.OnClickListener(this) { // from class: vc5
            public final /* synthetic */ FileAttachView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FileAttachView fileAttachView = this.b;
                switch (i2) {
                    case 0:
                        FileAttachView.w(fileAttachView);
                        break;
                    default:
                        Typeface typeface = FileAttachView.b1;
                        fileAttachView.getClass();
                        break;
                }
            }
        });
        addView(this.T0, re3Var7);
        AppCompatTextView appCompatTextView4 = new AppCompatTextView(getContext(), null);
        this.P0 = appCompatTextView4;
        appCompatTextView4.setId(yqb.view_file_attach__tv_title);
        AppCompatTextView appCompatTextView5 = this.P0;
        int i10 = this.L0.i;
        WeakHashMap weakHashMap = eaf.a;
        appCompatTextView5.setPaddingRelative(i10, 0, i10, 0);
        AppCompatTextView appCompatTextView6 = this.P0;
        Typeface typeface = b1;
        appCompatTextView6.setTypeface(typeface);
        this.P0.setSingleLine();
        this.P0.setTextSize(0, this.L0.I);
        this.P0.setEllipsize(truncateAt);
        this.P0.setTextColor(this.Z0.F);
        this.P0.setIncludeFontPadding(false);
        re3 re3Var8 = new re3(0, -2);
        int i11 = yqb.view_file_attach__iv_bg;
        re3Var8.i = i11;
        re3Var8.s = i11;
        re3Var8.u = yqb.view_file_attach__btn_load;
        re3Var8.k = yqb.view_file_attach__tv_subtitle;
        re3Var8.L = 1;
        re3Var8.K = 2;
        re3Var8.E = 0.0f;
        re3Var8.x = this.L0.i;
        ((ViewGroup.MarginLayoutParams) re3Var8).topMargin = 0;
        addView(this.P0, re3Var8);
        AppCompatTextView appCompatTextView7 = new AppCompatTextView(getContext(), null);
        this.Q0 = appCompatTextView7;
        appCompatTextView7.setId(yqb.view_file_attach__tv_subtitle);
        AppCompatTextView appCompatTextView8 = this.Q0;
        int i12 = this.L0.i;
        appCompatTextView8.setPaddingRelative(i12, 0, i12, 0);
        this.Q0.setTypeface(typeface);
        this.Q0.setSingleLine();
        this.Q0.setTextSize(0, this.L0.I);
        AppCompatTextView appCompatTextView9 = this.Q0;
        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
        appCompatTextView9.setEllipsize(truncateAt2);
        this.Q0.setTextColor(this.Z0.v);
        this.Q0.setIncludeFontPadding(false);
        re3 re3Var9 = new re3(0, -2);
        re3Var9.j = yqb.view_file_attach__tv_title;
        re3Var9.s = yqb.view_file_attach__iv_bg;
        re3Var9.u = yqb.view_file_attach__btn_load;
        re3Var9.k = yqb.view_file_attach__tv_duration;
        re3Var9.L = 1;
        re3Var9.E = 0.0f;
        addView(this.Q0, re3Var9);
        AppCompatTextView appCompatTextView10 = new AppCompatTextView(getContext(), null);
        this.R0 = appCompatTextView10;
        appCompatTextView10.setId(yqb.view_file_attach__tv_duration);
        AppCompatTextView appCompatTextView11 = this.R0;
        int i13 = this.L0.i;
        appCompatTextView11.setPaddingRelative(i13, 0, i13, 0);
        this.R0.setTypeface(typeface);
        this.R0.setSingleLine();
        this.R0.setTextSize(0, this.L0.H);
        this.R0.setEllipsize(truncateAt2);
        this.R0.setTextColor(this.Z0.v);
        this.R0.setVisibility(8);
        re3 re3Var10 = new re3(0, -2);
        re3Var10.j = yqb.view_file_attach__tv_subtitle;
        int i14 = yqb.view_file_attach__iv_bg;
        re3Var10.s = i14;
        re3Var10.u = yqb.view_file_attach__btn_load;
        re3Var10.l = i14;
        re3Var10.L = 1;
        re3Var10.E = 0.0f;
        addView(this.R0, re3Var10);
        AppCompatImageView appCompatImageView3 = new AppCompatImageView(getContext(), null);
        this.S0 = appCompatImageView3;
        appCompatImageView3.setId(yqb.view_file_attach__btn_load);
        this.S0.setScaleType(ImageView.ScaleType.FIT_XY);
        this.S0.setImageTintList(ColorStateList.valueOf(km4.y0.r(this).a().a(true).c.a));
        int i15 = this.L0.s;
        re3 re3Var11 = new re3(i15, i15);
        re3Var11.j = yqb.view_file_attach__big_preview_barrier;
        re3Var11.v = 0;
        re3Var11.setMarginEnd(this.L0.f);
        a24.Z(this.S0, 800L, new View.OnClickListener(this) { // from class: vc5
            public final /* synthetic */ FileAttachView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FileAttachView fileAttachView = this.b;
                switch (i) {
                    case 0:
                        FileAttachView.w(fileAttachView);
                        break;
                    default:
                        Typeface typeface2 = FileAttachView.b1;
                        fileAttachView.getClass();
                        break;
                }
            }
        });
        addView(this.S0, re3Var11);
        at7.i(this, new f5(7, this));
    }

    private qa9 getMusicAttachViewController() {
        if (this.Y0 == null) {
            this.Y0 = new qa9(this);
        }
        return this.Y0;
    }

    private String getSubtitleForDownload() {
        throw null;
    }

    private String getSubtitleForUpload() {
        throw null;
    }

    public static void w(FileAttachView fileAttachView) {
        if (fileAttachView.Y0 == null) {
            throw null;
        }
        fileAttachView.getMusicAttachViewController().getClass();
    }

    @Override // defpackage.pa9
    public final void g() {
        u10 u10Var = new u10(getContext());
        u10Var.l.setColor(0);
        u10Var.c = this.L0.v;
        u10Var.d = true;
        throw null;
    }

    public mn8 getMessageAttachmentsView() {
        if (this.M0 == null) {
            this.M0 = (MessageAttachmentsLayout) this.N0.inflate();
        }
        return this.M0.getView();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.Y0 != null) {
            qa9 musicAttachViewController = getMusicAttachViewController();
            getContext();
            musicAttachViewController.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.Y0 != null) {
            getMusicAttachViewController().g = true;
        }
    }

    public void setArtistName(CharSequence charSequence) {
        this.Q0.setVisibility(0);
        this.Q0.setText(charSequence);
    }

    public void setDurationText(String str) {
        this.R0.setText(str);
    }

    public void setListener(wc5 wc5Var) {
        qa9 qa9Var = this.Y0;
        if (qa9Var != null) {
            qa9Var.getClass();
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        super.setOnLongClickListener(onLongClickListener);
    }

    public void setPipRequestListener(ln8 ln8Var) {
        getMessageAttachmentsView().setPipRequestListener(ln8Var);
    }

    public void setPlayButtonPauseSelector(boolean z) {
        getContext();
        int i = phc.a;
        throw null;
    }

    public void setPlayButtonPlaySelector(boolean z) {
        getContext();
        int i = phc.a;
        throw null;
    }

    public void setPlayButtonPreview(String str) {
    }

    public void setTrackName(CharSequence charSequence) {
        this.P0.setText(charSequence);
    }
}
