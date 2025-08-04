package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.search.SearchMessageBottomWidget;
import one.me.chatscreen.videomsg.VideoMessageWidget;
import one.me.sdk.messagewrite.mention.SuggestionsWidget;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.upload.workers.UploadFileAttachWorker;

/* loaded from: classes2.dex */
public final class wua extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ Object Y;
    public /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wua(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.X) {
            case 0:
                wua wuaVar = new wua(3, (Continuation) obj3, 0);
                wuaVar.Z = (pue) obj;
                wuaVar.Y = (pda) obj2;
                jue jueVar = jue.a;
                wuaVar.o(jueVar);
                return jueVar;
            case 1:
                wua wuaVar2 = new wua((ShapeDrawable) this.Z, (Continuation) obj3, 1);
                wuaVar2.Y = (pda) obj2;
                jue jueVar2 = jue.a;
                wuaVar2.o(jueVar2);
                return jueVar2;
            case 2:
                wua wuaVar3 = new wua(3, (Continuation) obj3, 2);
                wuaVar3.Z = (le1) obj;
                wuaVar3.Y = (bka) obj2;
                return wuaVar3.o(jue.a);
            case 3:
                wua wuaVar4 = new wua((a1b) this.Y, (Continuation) obj3, 3, false);
                wuaVar4.Z = (ImageView) obj;
                jue jueVar3 = jue.a;
                wuaVar4.o(jueVar3);
                return jueVar3;
            case 4:
                wua wuaVar5 = new wua((a1b) this.Y, (Continuation) obj3, 4, false);
                wuaVar5.Z = (AppCompatTextView) obj;
                jue jueVar4 = jue.a;
                wuaVar5.o(jueVar4);
                return jueVar4;
            case 5:
                wua wuaVar6 = new wua((Context) this.Y, (Continuation) obj3, 5, false);
                wuaVar6.Z = (b1b) obj;
                jue jueVar5 = jue.a;
                wuaVar6.o(jueVar5);
                return jueVar5;
            case 6:
                wua wuaVar7 = new wua((rzb) this.Y, (Continuation) obj3, 6, false);
                wuaVar7.Z = (RecyclerView) obj;
                jue jueVar6 = jue.a;
                wuaVar7.o(jueVar6);
                return jueVar6;
            case 7:
                wua wuaVar8 = new wua(3, (Continuation) obj3, 7);
                wuaVar8.Z = (x1c) obj;
                wuaVar8.Y = (pda) obj2;
                jue jueVar7 = jue.a;
                wuaVar8.o(jueVar7);
                return jueVar7;
            case 8:
                wua wuaVar9 = new wua((RecordControlsWidget) this.Y, (Continuation) obj3, 8, false);
                wuaVar9.Z = (ImageView) obj;
                jue jueVar8 = jue.a;
                wuaVar9.o(jueVar8);
                return jueVar8;
            case 9:
                wua wuaVar10 = new wua((RecordControlsWidget) this.Y, (Continuation) obj3, 9, false);
                wuaVar10.Z = (TextView) obj;
                jue jueVar9 = jue.a;
                wuaVar10.o(jueVar9);
                return jueVar9;
            case 10:
                wua wuaVar11 = new wua((View) this.Y, (Continuation) obj3, 10, false);
                wuaVar11.Z = (View) obj;
                jue jueVar10 = jue.a;
                wuaVar11.o(jueVar10);
                return jueVar10;
            case 11:
                wua wuaVar12 = new wua((SearchMessageBottomWidget) this.Y, (Continuation) obj3, 11, false);
                wuaVar12.Z = (ConstraintLayout) obj;
                jue jueVar11 = jue.a;
                wuaVar12.o(jueVar11);
                return jueVar11;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                wua wuaVar13 = new wua(3, (Continuation) obj3, 12);
                wuaVar13.Z = (List) obj;
                wuaVar13.Y = (o46) obj2;
                return wuaVar13.o(jue.a);
            case 13:
                wua wuaVar14 = new wua(3, (Continuation) obj3, 13);
                wuaVar14.Z = (gwc) obj;
                wuaVar14.Y = (pda) obj2;
                jue jueVar12 = jue.a;
                wuaVar14.o(jueVar12);
                return jueVar12;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                wua wuaVar15 = new wua((dwc) this.Y, (Continuation) obj3, 14, false);
                wuaVar15.Z = (ConstraintLayout) obj;
                jue jueVar13 = jue.a;
                wuaVar15.o(jueVar13);
                return jueVar13;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                wua wuaVar16 = new wua((rdd) this.Z, (Continuation) obj3, 15);
                wuaVar16.Y = (pda) obj2;
                jue jueVar14 = jue.a;
                wuaVar16.o(jueVar14);
                return jueVar14;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                wua wuaVar17 = new wua(3, (Continuation) obj3, 16);
                wuaVar17.Z = (AppCompatImageView) obj;
                wuaVar17.Y = (pda) obj2;
                jue jueVar15 = jue.a;
                wuaVar17.o(jueVar15);
                return jueVar15;
            case LangUtils.HASH_SEED /* 17 */:
                wua wuaVar18 = new wua((sud) this.Z, (Context) this.Y, (Continuation) obj3);
                jue jueVar16 = jue.a;
                wuaVar18.o(jueVar16);
                return jueVar16;
            case 18:
                wua wuaVar19 = new wua((SuggestionsWidget) this.Z, (Continuation) obj3, 18);
                wuaVar19.Y = (pda) obj2;
                jue jueVar17 = jue.a;
                wuaVar19.o(jueVar17);
                return jueVar17;
            case 19:
                wua wuaVar20 = new wua((View) this.Y, (Continuation) obj3, 19, false);
                wuaVar20.Z = (ImageView) obj;
                jue jueVar18 = jue.a;
                wuaVar20.o(jueVar18);
                return jueVar18;
            case 20:
                wua wuaVar21 = new wua((UploadFileAttachWorker) this.Y, (Continuation) obj3, 20, false);
                wuaVar21.Z = (Throwable) obj2;
                jue jueVar19 = jue.a;
                wuaVar21.o(jueVar19);
                return jueVar19;
            default:
                wua wuaVar22 = new wua((VideoMessageWidget) this.Y, (Continuation) obj3, 21, false);
                wuaVar22.Z = (TextView) obj;
                jue jueVar20 = jue.a;
                wuaVar22.o(jueVar20);
                return jueVar20;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        qja qjaVar;
        switch (this.X) {
            case 0:
                wx3.H(obj);
                ((pue) this.Z).setBackground(new RippleDrawable(ColorStateList.valueOf(((pda) this.Y).c().a.c), null, new ColorDrawable(-65536)));
                break;
            case 1:
                wx3.H(obj);
                ((ShapeDrawable) this.Z).getPaint().setColor(((pda) this.Y).h().j);
                break;
            case 2:
                wx3.H(obj);
                le1 le1Var = (le1) this.Z;
                bka bkaVar = (bka) this.Y;
                int size = bkaVar.c.size();
                Map map = bkaVar.c;
                qja qjaVar2 = bkaVar.a;
                if (size > 1) {
                    if (le1Var == null && (le1Var = bkaVar.d) == null) {
                        le1Var = bkaVar.e;
                    }
                    qjaVar = (qja) map.get(le1Var);
                    if (qjaVar == null) {
                    }
                } else {
                    qjaVar = (qja) o23.W(map.values());
                    if (qjaVar != null) {
                        if (!qjaVar.a.l() && qjaVar2.a.a()) {
                        }
                    }
                }
                break;
            case 3:
                wx3.H(obj);
                ImageView imageView = (ImageView) this.Z;
                a1b a1bVar = (a1b) this.Y;
                Integer num = a1bVar.b;
                imageView.setImageTintList(ColorStateList.valueOf(num != null ? a1bVar.getCurrentTheme().i(num.intValue()) : a1bVar.getCurrentTheme().getIcon().f));
                break;
            case 4:
                wx3.H(obj);
                AppCompatTextView appCompatTextView = (AppCompatTextView) this.Z;
                a1b a1bVar2 = (a1b) this.Y;
                Integer num2 = a1bVar2.b;
                appCompatTextView.setTextColor(num2 != null ? a1bVar2.getCurrentTheme().i(num2.intValue()) : a1bVar2.getCurrentTheme().getText().e);
                break;
            case 5:
                wx3.H(obj);
                b1b b1bVar = (b1b) this.Z;
                b1bVar.setBackground(new ColorDrawable(b1bVar.getCurrentTheme().b().f));
                km4.d(km4.y0.n((Context) this.Y), b1bVar);
                break;
            case 6:
                wx3.H(obj);
                ((RecyclerView) this.Z).setBackground(swb.M(Integer.valueOf(km4.y0.n(((rzb) this.Y).a).g().b().f), null, null, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}));
                break;
            case 7:
                wx3.H(obj);
                ((x1c) this.Z).a2.setColor(((pda) this.Y).h().k);
                break;
            case 8:
                wx3.H(obj);
                ImageView imageView2 = (ImageView) this.Z;
                RecordControlsWidget recordControlsWidget = (RecordControlsWidget) this.Y;
                Drawable drawable = (Drawable) recordControlsWidget.R0.getValue();
                s59 s59Var = km4.y0;
                s59Var.r(imageView2);
                js.D(drawable, -1);
                js.D(recordControlsWidget.D0(), s59Var.r(imageView2).a().o().e.g);
                break;
            case 9:
                wx3.H(obj);
                TextView textView = (TextView) this.Z;
                s59 s59Var2 = km4.y0;
                textView.setTextColor(s59Var2.r(textView).getText().f);
                k77[] k77VarArr = RecordControlsWidget.m1;
                js.D((InsetDrawable) ((RecordControlsWidget) this.Y).S0.getValue(), s59Var2.r(textView).getIcon().i);
                break;
            case 10:
                wx3.H(obj);
                View view = (View) this.Z;
                s59 s59Var3 = km4.y0;
                ((View) this.Y).setBackgroundColor(s59Var3.r(view).b().i);
                ((TextView) view.findViewById(mqb.oneme_settings_privacy_onboarding_content_title)).setTextColor(s59Var3.r(view).getText().e);
                break;
            case 11:
                wx3.H(obj);
                ConstraintLayout constraintLayout = (ConstraintLayout) this.Z;
                k77[] k77VarArr2 = SearchMessageBottomWidget.w0;
                SearchMessageBottomWidget searchMessageBottomWidget = (SearchMessageBottomWidget) this.Y;
                constraintLayout.setBackgroundColor(searchMessageBottomWidget.r0().a.a);
                searchMessageBottomWidget.m0().setTextColor(searchMessageBottomWidget.r0().b.b);
                searchMessageBottomWidget.n0().setBackgroundColor(searchMessageBottomWidget.r0().c.d);
                searchMessageBottomWidget.q0(searchMessageBottomWidget.o0(), searchMessageBottomWidget.Y);
                searchMessageBottomWidget.q0(searchMessageBottomWidget.l0(), searchMessageBottomWidget.Z);
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                wx3.H(obj);
                break;
            case 13:
                wx3.H(obj);
                ((gwc) this.Z).setBackgroundColor(((pda) this.Y).b().k);
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                wx3.H(obj);
                ConstraintLayout constraintLayout2 = (ConstraintLayout) this.Z;
                dwc dwcVar = (dwc) this.Y;
                ImageView imageView3 = dwcVar.J0;
                s59 s59Var4 = km4.y0;
                s59Var4.r(constraintLayout2);
                imageView3.setColorFilter(-16745729);
                dwcVar.K0.setTextColor(s59Var4.r(constraintLayout2).getText().e);
                dwcVar.L0.setTextColor(s59Var4.r(constraintLayout2).getText().f);
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                wx3.H(obj);
                pda pdaVar = (pda) this.Y;
                rdd rddVar = (rdd) this.Z;
                rddVar.Q0.setBackgroundColor(pdaVar.b().h);
                rddVar.K0.setTextColor(pdaVar.getText().e);
                AppCompatEditText appCompatEditText = rddVar.L0;
                appCompatEditText.setTextColor(pdaVar.getText().e);
                appCompatEditText.setHintTextColor(pdaVar.getText().h);
                rddVar.M0.setTextColor(-16745729);
                rddVar.S0.setTextColor(pdaVar.getText().f);
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                wx3.H(obj);
                ((AppCompatImageView) this.Z).setImageTintList(ColorStateList.valueOf(((pda) this.Y).getIcon().i));
                break;
            case LangUtils.HASH_SEED /* 17 */:
                wx3.H(obj);
                sud sudVar = (sud) this.Z;
                js.D(sudVar.J0, km4.y0.n((Context) this.Y).g().b().a.g);
                ix1 ix1Var = sudVar.P0;
                if (ix1Var != null) {
                    if (sudVar.K0 != null) {
                        sudVar.K0 = sudVar.H();
                    }
                    hud hudVar = ix1Var.b;
                    sudVar.F(hudVar.Y);
                    sudVar.G(hudVar.Z);
                }
                break;
            case 18:
                wx3.H(obj);
                pda pdaVar2 = (pda) this.Y;
                k77[] k77VarArr3 = SuggestionsWidget.F0;
                SuggestionsWidget suggestionsWidget = (SuggestionsWidget) this.Z;
                suggestionsWidget.y0().setTextColor(pdaVar2.getText().g);
                suggestionsWidget.x0().setBackgroundColor(pdaVar2.getIcon().g);
                k77[] k77VarArr4 = SuggestionsWidget.F0;
                k77 k77Var = k77VarArr4[4];
                ((AppCompatImageView) suggestionsWidget.B0.getValue()).setImageTintList(ColorStateList.valueOf(pdaVar2.getIcon().f));
                k77 k77Var2 = k77VarArr4[5];
                ((AppCompatTextView) suggestionsWidget.C0.getValue()).setTextColor(pdaVar2.getText().e);
                break;
            case 19:
                wx3.H(obj);
                ImageView imageView4 = (ImageView) this.Z;
                s59 s59Var5 = km4.y0;
                View view2 = (View) this.Y;
                s59Var5.r(view2);
                imageView4.setColorFilter(-1);
                imageView4.setBackgroundColor(s59Var5.r(view2).b().a.j);
                break;
            case 20:
                wx3.H(obj);
                Throwable th = (Throwable) this.Z;
                if (th != null) {
                    UploadFileAttachWorker uploadFileAttachWorker = (UploadFileAttachWorker) this.Y;
                    uploadFileAttachWorker.e(th);
                    uploadFileAttachWorker.G0 = gh7.a();
                }
                break;
            default:
                wx3.H(obj);
                TextView textView2 = (TextView) this.Z;
                s59 s59Var6 = km4.y0;
                s59Var6.r(textView2);
                textView2.setTextColor(-1);
                ((GradientDrawable) textView2.getBackground()).setColor(s59Var6.r(textView2).b().a.g);
                k77[] k77VarArr5 = VideoMessageWidget.y0;
                js.D((InsetDrawable) ((VideoMessageWidget) this.Y).X.getValue(), s59Var6.r(textView2).e().a);
                break;
        }
        return jue.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wua(sud sudVar, Context context, Continuation continuation) {
        super(3, continuation);
        this.X = 17;
        this.Z = sudVar;
        this.Y = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wua(Object obj, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.Z = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wua(Object obj, Continuation continuation, int i, boolean z) {
        super(3, continuation);
        this.X = i;
        this.Y = obj;
    }
}
