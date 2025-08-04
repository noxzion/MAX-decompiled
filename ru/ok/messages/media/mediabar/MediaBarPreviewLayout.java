package ru.ok.messages.media.mediabar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a24;
import defpackage.at7;
import defpackage.bl7;
import defpackage.dh4;
import defpackage.e07;
import defpackage.fja;
import defpackage.gq3;
import defpackage.hr1;
import defpackage.j2b;
import defpackage.k93;
import defpackage.lz7;
import defpackage.mi2;
import defpackage.mmb;
import defpackage.mz7;
import defpackage.n51;
import defpackage.nz7;
import defpackage.o2a;
import defpackage.pwc;
import defpackage.r10;
import defpackage.r7e;
import defpackage.re3;
import defpackage.tg;
import defpackage.vl;
import defpackage.w84;
import defpackage.wce;
import defpackage.wk0;
import defpackage.wk7;
import defpackage.xhe;
import defpackage.yge;
import defpackage.yqb;
import defpackage.z2;
import defpackage.zg4;
import defpackage.zhc;
import defpackage.zrb;
import java.lang.reflect.Field;
import ru.ok.messages.media.mediabar.ActLocalMedias;
import ru.ok.messages.media.mediabar.MediaBarPreviewLayout;
import ru.ok.messages.messages.widgets.MessageComposeEditText;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public class MediaBarPreviewLayout extends ConstraintLayout implements nz7, xhe {
    public static final /* synthetic */ int f1 = 0;
    public final zg4 K0;
    public final View L0;
    public final View M0;
    public final View N0;
    public final RecyclerView O0;
    public final View P0;
    public final ImageButton Q0;
    public final ImageButton R0;
    public final ImageButton S0;
    public final ImageButton T0;
    public final MessageComposeEditText U0;
    public final wk7 V0;
    public final mz7 W0;
    public lz7 X0;
    public Toast Y0;
    public final tg Z0;
    public final j2b a1;
    public boolean b1;
    public boolean c1;
    public boolean d1;
    public int e1;

    public MediaBarPreviewLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b1 = false;
        this.c1 = true;
        this.d1 = false;
        this.e1 = -1;
        k93 k93VarB = vl.b();
        getContext();
        zg4 zg4VarB = zg4.b();
        this.K0 = zg4VarB;
        o2a o2aVar = (o2a) k93VarB;
        tg tgVarC = o2aVar.c();
        this.Z0 = tgVarC;
        wk7 wk7VarJ = o2aVar.j();
        this.V0 = wk7VarJ;
        r10 r10VarD = o2aVar.d();
        this.a1 = o2aVar.n();
        bl7 bl7Var = (bl7) o2aVar.getAccessor().c(bl7.class);
        View.inflate(getContext(), zrb.cl_media_bar_preview_layout, this);
        this.M0 = findViewById(yqb.cl_media_bar_preview_layout__top_panel);
        this.L0 = findViewById(yqb.cl_media_bar_preview_layout__bottom_panel);
        this.N0 = findViewById(yqb.media_bar_view__bottom_shadow);
        this.P0 = findViewById(yqb.cl_media_bar_preview_layout__separator_middle);
        RecyclerView recyclerView = (RecyclerView) findViewById(yqb.cl_media_bar_preview_layout__rv_selected);
        this.O0 = recyclerView;
        ImageButton imageButton = (ImageButton) findViewById(yqb.cl_media_bar_preview_layout__ib_send);
        this.Q0 = imageButton;
        ImageButton imageButton2 = (ImageButton) findViewById(yqb.cl_media_bar_preview_layout__ib_file);
        this.R0 = imageButton2;
        ImageButton imageButton3 = (ImageButton) findViewById(yqb.cl_media_bar_preview_layout__ib_collage);
        this.S0 = imageButton3;
        ImageButton imageButton4 = (ImageButton) findViewById(yqb.cl_media_bar_preview_layout__ib_cancel);
        this.T0 = imageButton4;
        MessageComposeEditText messageComposeEditText = (MessageComposeEditText) findViewById(yqb.cl_media_bar_preview_layout__edit_message);
        this.U0 = messageComposeEditText;
        c();
        w();
        recyclerView.setHasFixedSize(true);
        getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(0, false));
        recyclerView.setItemAnimator(new w84());
        recyclerView.j(new n51(zg4VarB.b, 4));
        mz7 mz7Var = new mz7(getContext(), this, tgVarC, r10VarD, wk7VarJ, bl7Var);
        this.W0 = mz7Var;
        mz7Var.A(true);
        recyclerView.setAdapter(this.W0);
        messageComposeEditText.addTextChangedListener(new z2(4, this));
        messageComposeEditText.setInputType(933968);
        new yge(messageComposeEditText, e07.a(messageComposeEditText.getContext())).a();
        final int i = 0;
        a24.Z(imageButton, 300L, new View.OnClickListener(this) { // from class: kz7
            public final /* synthetic */ MediaBarPreviewLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                MediaBarPreviewLayout mediaBarPreviewLayout = this.b;
                switch (i) {
                    case 0:
                        if (mediaBarPreviewLayout.X0 != null) {
                            if (mediaBarPreviewLayout.b1) {
                                yzc yzcVar = mediaBarPreviewLayout.a1.b;
                                yzcVar.getClass();
                                int iO = (int) yzcVar.o(PmsKey.f57maxattachcount, 12);
                                if (mediaBarPreviewLayout.V0.f.b() > iO) {
                                    a06.H(0, mediaBarPreviewLayout.getContext(), dhe.s(bic.a, iO, mediaBarPreviewLayout.getContext()));
                                    break;
                                }
                            }
                            ((ActLocalMedias) mediaBarPreviewLayout.X0).n0();
                            break;
                        }
                        break;
                    case 1:
                        int i2 = MediaBarPreviewLayout.f1;
                        pwc pwcVar = mediaBarPreviewLayout.V0.f;
                        pwcVar.p(pwcVar.l == 2 ? 1 : 2);
                        mediaBarPreviewLayout.w();
                        pwc pwcVar2 = mediaBarPreviewLayout.V0.f;
                        if (pwcVar2.l != 2) {
                            mediaBarPreviewLayout.y(cic.D2);
                            break;
                        } else {
                            mediaBarPreviewLayout.y(pwcVar2.b() > 1 ? cic.C2 : cic.B2);
                            break;
                        }
                    case 2:
                        int i3 = MediaBarPreviewLayout.f1;
                        pwc pwcVar3 = mediaBarPreviewLayout.V0.f;
                        pwcVar3.p(pwcVar3.l != 3 ? 3 : 1);
                        mediaBarPreviewLayout.w();
                        if (mediaBarPreviewLayout.V0.f.l != 3) {
                            mediaBarPreviewLayout.y(cic.F2);
                            break;
                        } else {
                            mediaBarPreviewLayout.y(cic.A2);
                            break;
                        }
                    default:
                        pwc pwcVar4 = mediaBarPreviewLayout.V0.f;
                        pwcVar4.a.clear();
                        pwcVar4.n();
                        lz7 lz7Var = mediaBarPreviewLayout.X0;
                        if (lz7Var != null) {
                            ActLocalMedias actLocalMedias = (ActLocalMedias) lz7Var;
                            if (hhd.f(actLocalMedias.b1, "SELECTED_MEDIA_ALBUM")) {
                                actLocalMedias.Y();
                            } else {
                                actLocalMedias.s0();
                            }
                        }
                        mediaBarPreviewLayout.W0.m();
                        break;
                }
            }
        });
        imageButton.setLongClickable(true);
        imageButton.setOnLongClickListener(new wk0(2, this));
        final int i2 = 1;
        a24.Z(imageButton2, 300L, new View.OnClickListener(this) { // from class: kz7
            public final /* synthetic */ MediaBarPreviewLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                MediaBarPreviewLayout mediaBarPreviewLayout = this.b;
                switch (i2) {
                    case 0:
                        if (mediaBarPreviewLayout.X0 != null) {
                            if (mediaBarPreviewLayout.b1) {
                                yzc yzcVar = mediaBarPreviewLayout.a1.b;
                                yzcVar.getClass();
                                int iO = (int) yzcVar.o(PmsKey.f57maxattachcount, 12);
                                if (mediaBarPreviewLayout.V0.f.b() > iO) {
                                    a06.H(0, mediaBarPreviewLayout.getContext(), dhe.s(bic.a, iO, mediaBarPreviewLayout.getContext()));
                                    break;
                                }
                            }
                            ((ActLocalMedias) mediaBarPreviewLayout.X0).n0();
                            break;
                        }
                        break;
                    case 1:
                        int i22 = MediaBarPreviewLayout.f1;
                        pwc pwcVar = mediaBarPreviewLayout.V0.f;
                        pwcVar.p(pwcVar.l == 2 ? 1 : 2);
                        mediaBarPreviewLayout.w();
                        pwc pwcVar2 = mediaBarPreviewLayout.V0.f;
                        if (pwcVar2.l != 2) {
                            mediaBarPreviewLayout.y(cic.D2);
                            break;
                        } else {
                            mediaBarPreviewLayout.y(pwcVar2.b() > 1 ? cic.C2 : cic.B2);
                            break;
                        }
                    case 2:
                        int i3 = MediaBarPreviewLayout.f1;
                        pwc pwcVar3 = mediaBarPreviewLayout.V0.f;
                        pwcVar3.p(pwcVar3.l != 3 ? 3 : 1);
                        mediaBarPreviewLayout.w();
                        if (mediaBarPreviewLayout.V0.f.l != 3) {
                            mediaBarPreviewLayout.y(cic.F2);
                            break;
                        } else {
                            mediaBarPreviewLayout.y(cic.A2);
                            break;
                        }
                    default:
                        pwc pwcVar4 = mediaBarPreviewLayout.V0.f;
                        pwcVar4.a.clear();
                        pwcVar4.n();
                        lz7 lz7Var = mediaBarPreviewLayout.X0;
                        if (lz7Var != null) {
                            ActLocalMedias actLocalMedias = (ActLocalMedias) lz7Var;
                            if (hhd.f(actLocalMedias.b1, "SELECTED_MEDIA_ALBUM")) {
                                actLocalMedias.Y();
                            } else {
                                actLocalMedias.s0();
                            }
                        }
                        mediaBarPreviewLayout.W0.m();
                        break;
                }
            }
        });
        final int i3 = 2;
        a24.Z(imageButton3, 300L, new View.OnClickListener(this) { // from class: kz7
            public final /* synthetic */ MediaBarPreviewLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                MediaBarPreviewLayout mediaBarPreviewLayout = this.b;
                switch (i3) {
                    case 0:
                        if (mediaBarPreviewLayout.X0 != null) {
                            if (mediaBarPreviewLayout.b1) {
                                yzc yzcVar = mediaBarPreviewLayout.a1.b;
                                yzcVar.getClass();
                                int iO = (int) yzcVar.o(PmsKey.f57maxattachcount, 12);
                                if (mediaBarPreviewLayout.V0.f.b() > iO) {
                                    a06.H(0, mediaBarPreviewLayout.getContext(), dhe.s(bic.a, iO, mediaBarPreviewLayout.getContext()));
                                    break;
                                }
                            }
                            ((ActLocalMedias) mediaBarPreviewLayout.X0).n0();
                            break;
                        }
                        break;
                    case 1:
                        int i22 = MediaBarPreviewLayout.f1;
                        pwc pwcVar = mediaBarPreviewLayout.V0.f;
                        pwcVar.p(pwcVar.l == 2 ? 1 : 2);
                        mediaBarPreviewLayout.w();
                        pwc pwcVar2 = mediaBarPreviewLayout.V0.f;
                        if (pwcVar2.l != 2) {
                            mediaBarPreviewLayout.y(cic.D2);
                            break;
                        } else {
                            mediaBarPreviewLayout.y(pwcVar2.b() > 1 ? cic.C2 : cic.B2);
                            break;
                        }
                    case 2:
                        int i32 = MediaBarPreviewLayout.f1;
                        pwc pwcVar3 = mediaBarPreviewLayout.V0.f;
                        pwcVar3.p(pwcVar3.l != 3 ? 3 : 1);
                        mediaBarPreviewLayout.w();
                        if (mediaBarPreviewLayout.V0.f.l != 3) {
                            mediaBarPreviewLayout.y(cic.F2);
                            break;
                        } else {
                            mediaBarPreviewLayout.y(cic.A2);
                            break;
                        }
                    default:
                        pwc pwcVar4 = mediaBarPreviewLayout.V0.f;
                        pwcVar4.a.clear();
                        pwcVar4.n();
                        lz7 lz7Var = mediaBarPreviewLayout.X0;
                        if (lz7Var != null) {
                            ActLocalMedias actLocalMedias = (ActLocalMedias) lz7Var;
                            if (hhd.f(actLocalMedias.b1, "SELECTED_MEDIA_ALBUM")) {
                                actLocalMedias.Y();
                            } else {
                                actLocalMedias.s0();
                            }
                        }
                        mediaBarPreviewLayout.W0.m();
                        break;
                }
            }
        });
        final int i4 = 3;
        a24.Z(imageButton4, 300L, new View.OnClickListener(this) { // from class: kz7
            public final /* synthetic */ MediaBarPreviewLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                MediaBarPreviewLayout mediaBarPreviewLayout = this.b;
                switch (i4) {
                    case 0:
                        if (mediaBarPreviewLayout.X0 != null) {
                            if (mediaBarPreviewLayout.b1) {
                                yzc yzcVar = mediaBarPreviewLayout.a1.b;
                                yzcVar.getClass();
                                int iO = (int) yzcVar.o(PmsKey.f57maxattachcount, 12);
                                if (mediaBarPreviewLayout.V0.f.b() > iO) {
                                    a06.H(0, mediaBarPreviewLayout.getContext(), dhe.s(bic.a, iO, mediaBarPreviewLayout.getContext()));
                                    break;
                                }
                            }
                            ((ActLocalMedias) mediaBarPreviewLayout.X0).n0();
                            break;
                        }
                        break;
                    case 1:
                        int i22 = MediaBarPreviewLayout.f1;
                        pwc pwcVar = mediaBarPreviewLayout.V0.f;
                        pwcVar.p(pwcVar.l == 2 ? 1 : 2);
                        mediaBarPreviewLayout.w();
                        pwc pwcVar2 = mediaBarPreviewLayout.V0.f;
                        if (pwcVar2.l != 2) {
                            mediaBarPreviewLayout.y(cic.D2);
                            break;
                        } else {
                            mediaBarPreviewLayout.y(pwcVar2.b() > 1 ? cic.C2 : cic.B2);
                            break;
                        }
                    case 2:
                        int i32 = MediaBarPreviewLayout.f1;
                        pwc pwcVar3 = mediaBarPreviewLayout.V0.f;
                        pwcVar3.p(pwcVar3.l != 3 ? 3 : 1);
                        mediaBarPreviewLayout.w();
                        if (mediaBarPreviewLayout.V0.f.l != 3) {
                            mediaBarPreviewLayout.y(cic.F2);
                            break;
                        } else {
                            mediaBarPreviewLayout.y(cic.A2);
                            break;
                        }
                    default:
                        pwc pwcVar4 = mediaBarPreviewLayout.V0.f;
                        pwcVar4.a.clear();
                        pwcVar4.n();
                        lz7 lz7Var = mediaBarPreviewLayout.X0;
                        if (lz7Var != null) {
                            ActLocalMedias actLocalMedias = (ActLocalMedias) lz7Var;
                            if (hhd.f(actLocalMedias.b1, "SELECTED_MEDIA_ALBUM")) {
                                actLocalMedias.Y();
                            } else {
                                actLocalMedias.s0();
                            }
                        }
                        mediaBarPreviewLayout.W0.m();
                        break;
                }
            }
        });
    }

    public final void A() {
        boolean z = true;
        boolean z2 = this.a1.c.s() && !this.c1;
        this.c1 = false;
        wk7 wk7Var = this.V0;
        int iB = wk7Var.f.b();
        View view = this.M0;
        if (iB == 0) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
            int i = this.e1;
            if (i != -1 && i < iB) {
                this.O0.B0(iB - 1);
            }
        }
        this.e1 = iB;
        boolean z3 = this.b1;
        pwc pwcVar = wk7Var.f;
        ImageButton imageButton = this.R0;
        ImageButton imageButton2 = this.S0;
        if (z3) {
            imageButton2.setVisibility(8);
            imageButton.setVisibility(8);
            B(pwcVar.b() > 0);
        } else {
            this.Q0.setVisibility(0);
            int iB2 = pwcVar.b();
            boolean z4 = iB2 > 1;
            tg tgVar = this.Z0;
            if (z2) {
                if (z4) {
                    tgVar.a(imageButton2);
                } else {
                    tgVar.c(imageButton2);
                }
            } else if (z4) {
                imageButton2.setVisibility(0);
            } else {
                imageButton2.setVisibility(8);
            }
            if (!this.d1 && iB2 <= 0) {
                z = false;
            }
            if (z2) {
                if (z) {
                    tgVar.a(imageButton);
                } else {
                    tgVar.c(imageButton);
                }
            } else if (z) {
                imageButton.setVisibility(0);
            } else {
                imageButton.setVisibility(8);
            }
        }
        CharSequence charSequence = pwcVar.k;
        if (charSequence != null) {
            this.U0.setText(charSequence);
        }
        w();
        this.W0.m();
    }

    public final void B(boolean z) {
        Editable text = this.U0.getText();
        this.Q0.setVisibility((z || !TextUtils.isEmpty(text != null ? text.toString().trim() : null)) ? 0 : 8);
    }

    @Override // defpackage.xhe
    public final void c() {
        Context context = getContext();
        r7e r7eVar = wce.a0;
        wce wceVarE = fja.E(context);
        setBackgroundColor(0);
        this.O0.setBackgroundColor(wceVarE.m);
        View view = this.M0;
        int i = wceVarE.m;
        view.setBackgroundColor(i);
        this.L0.setBackgroundColor(i);
        this.P0.setBackgroundColor(wceVarE.K);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageButton imageButton = this.Q0;
        int i2 = wceVarE.k;
        imageButton.setColorFilter(i2, mode);
        imageButton.setBackground(wceVarE.a());
        re3 re3Var = (re3) imageButton.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) re3Var).width = -2;
        imageButton.setLayoutParams(re3Var);
        at7.C(imageButton, 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageButton.getLayoutParams();
        if (marginLayoutParams.bottomMargin != 0) {
            marginLayoutParams.bottomMargin = 0;
            imageButton.setLayoutParams(marginLayoutParams);
        }
        RippleDrawable rippleDrawableA = wceVarE.a();
        ImageButton imageButton2 = this.R0;
        imageButton2.setBackground(rippleDrawableA);
        RippleDrawable rippleDrawableA2 = wceVarE.a();
        ImageButton imageButton3 = this.S0;
        imageButton3.setBackground(rippleDrawableA2);
        int i3 = wceVarE.w;
        imageButton2.setColorFilter(i3, mode);
        imageButton3.setColorFilter(i3, mode);
        ImageButton imageButton4 = this.T0;
        imageButton4.setColorFilter(i3, mode);
        imageButton4.setBackground(wceVarE.a());
        RippleDrawable rippleDrawable = new RippleDrawable(ColorStateList.valueOf(wceVarE.i), i != 0 ? new ColorDrawable(i) : null, null);
        rippleDrawable.setRadius(this.K0.n);
        imageButton4.setBackground(rippleDrawable);
        MessageComposeEditText messageComposeEditText = this.U0;
        messageComposeEditText.setTextColor(wceVarE.F);
        messageComposeEditText.setHintTextColor(wceVarE.M);
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            int i4 = declaredField.getInt(messageComposeEditText);
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(messageComposeEditText);
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            Drawable drawableB = gq3.b(messageComposeEditText.getContext(), i4);
            drawableB.setColorFilter(new PorterDuffColorFilter(i2, mode));
            Drawable drawableB2 = gq3.b(messageComposeEditText.getContext(), i4);
            drawableB2.setColorFilter(new PorterDuffColorFilter(i2, mode));
            declaredField3.set(obj, new Drawable[]{drawableB, drawableB2});
        } catch (Throwable unused) {
        }
    }

    public int getBottomShadowHeight() {
        return this.N0.getHeight();
    }

    public int getContentHeight() {
        MessageComposeEditText messageComposeEditText = this.U0;
        int measuredHeight = messageComposeEditText.getVisibility() == 0 ? messageComposeEditText.getMeasuredHeight() : 0;
        View view = this.M0;
        if (view.getVisibility() == 0) {
            measuredHeight += view.getMeasuredHeight();
        }
        int paddingBottom = getPaddingBottom();
        this.K0.getClass();
        if (paddingBottom < dh4.b((int) 200.0f)) {
            measuredHeight += getPaddingBottom();
        }
        return getPaddingTop() + measuredHeight;
    }

    public int getHeightWithoutShadow() {
        return getHeight() - this.N0.getHeight();
    }

    public Pair<Integer, Integer> getScrollPosition() {
        LinearLayoutManager linearLayoutManager;
        int iW0;
        View viewR;
        RecyclerView recyclerView = this.O0;
        return (!(recyclerView.getLayoutManager() instanceof LinearLayoutManager) || recyclerView.getWidth() == 0 || (viewR = linearLayoutManager.r((iW0 = (linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager()).W0()))) == null) ? new Pair<>(0, 0) : new Pair<>(Integer.valueOf(iW0), Integer.valueOf(viewR.getLeft() - (this.K0.i / 2)));
    }

    public void setAnimojisEnabled(boolean z) {
        MessageComposeEditText messageComposeEditText = this.U0;
        if (messageComposeEditText != null) {
            messageComposeEditText.setAnimojiEnabled(z);
        }
    }

    public void setChatMode(mi2 mi2Var) {
        int i = ((Boolean) mi2Var.a.getValue()).booleanValue() ? zhc.e0 : zhc.V;
        ImageButton imageButton = this.Q0;
        imageButton.setImageResource(i);
        imageButton.setLongClickable(((Boolean) mi2Var.a.getValue()).booleanValue());
    }

    public void setFullScreen(boolean z) {
        this.d1 = z;
        A();
        c();
    }

    public void setListener(lz7 lz7Var) {
        this.X0 = lz7Var;
    }

    public void setMessageEdit(boolean z) {
        this.b1 = z;
        A();
        c();
    }

    public void setShouldApplyHighlight(boolean z) {
        this.W0.y0 = z;
    }

    public final void w() {
        int iT = hr1.t(this.V0.f.l);
        ImageButton imageButton = this.R0;
        ImageButton imageButton2 = this.S0;
        if (iT == 1) {
            imageButton2.setImageResource(zhc.r);
            imageButton.setImageResource(zhc.A);
        } else if (iT != 2) {
            imageButton2.setImageResource(zhc.r);
            imageButton.setImageResource(zhc.z);
        } else {
            imageButton2.setImageResource(zhc.s);
            imageButton.setImageResource(zhc.z);
        }
    }

    public final void x(int i) {
        RecyclerView recyclerView = this.O0;
        if (!(recyclerView.getLayoutManager() instanceof LinearLayoutManager) || recyclerView.getWidth() == 0) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        View childAt = recyclerView.getChildAt(i);
        linearLayoutManager.n1(i, Math.max(0, (recyclerView.getWidth() / 2) - ((childAt != null ? childAt.getWidth() : getContext().getResources().getDimensionPixelOffset(mmb.compose_view_item_height) - this.K0.i) / 2)));
    }

    public final void y(int i) throws Resources.NotFoundException {
        Toast toast = this.Y0;
        if (toast != null) {
            toast.cancel();
        }
        Toast toastMakeText = Toast.makeText(getContext(), i, 0);
        this.Y0 = toastMakeText;
        toastMakeText.show();
    }
}
