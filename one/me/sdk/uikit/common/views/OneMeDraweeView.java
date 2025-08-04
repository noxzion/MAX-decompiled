package one.me.sdk.uikit.common.views;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.a06;
import defpackage.er6;
import defpackage.fr6;
import defpackage.nv6;
import defpackage.o3e;
import defpackage.o5;
import defpackage.oq6;
import defpackage.p23;
import defpackage.p36;
import defpackage.q36;
import defpackage.qcc;
import defpackage.tr6;
import defpackage.ywa;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lone/me/sdk/uikit/common/views/OneMeDraweeView;", "Lcom/facebook/drawee/view/SimpleDraweeView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "withAutoPlay", "Ljue;", "setupNewController", "(Z)V", "common_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public class OneMeDraweeView extends SimpleDraweeView {
    public static final /* synthetic */ int F0 = 0;
    public final String B0;
    public final qcc C0;
    public final o5 D0;
    public boolean E0;

    public OneMeDraweeView(Context context) {
        super(context);
        this.B0 = getClass().getName();
        this.C0 = new qcc();
        this.D0 = new o5(3, this);
        setupNewController(false);
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (Looper.getMainLooper().isCurrentThread()) {
            super.invalidateDrawable(drawable);
            return;
        }
        Handler handler = getHandler();
        if (handler != null) {
            handler.postAtFrontOfQueue(new q36(this, 12, drawable));
        } else {
            post(new p36(this, 15, drawable));
        }
    }

    public final void o(tr6 tr6Var, tr6 tr6Var2) {
        o3e er6Var;
        qcc qccVar = this.C0;
        if (tr6Var == null) {
            if (tr6Var2 == null) {
                setController(null);
                return;
            }
            fr6 fr6VarU = a06.u();
            fr6VarU.getClass();
            qccVar.a(new er6(fr6VarU, tr6Var2, null));
            if (getController() == null) {
                setupNewController(this.E0);
                return;
            }
            return;
        }
        if (tr6Var2 != null) {
            fr6 fr6VarU2 = a06.u();
            fr6VarU2.getClass();
            er6 er6Var2 = new er6(fr6VarU2, tr6Var, null);
            fr6 fr6VarU3 = a06.u();
            fr6VarU3.getClass();
            er6Var = new nv6(p23.B(er6Var2, new er6(fr6VarU3, tr6Var2, null)), false);
        } else {
            fr6 fr6VarU4 = a06.u();
            fr6VarU4.getClass();
            er6Var = new er6(fr6VarU4, tr6Var, null);
        }
        qccVar.a(er6Var);
        if (getController() == null) {
            setupNewController(this.E0);
        }
    }

    public void p(oq6 oq6Var, Animatable animatable) {
    }

    public final void setupNewController(boolean withAutoPlay) {
        this.E0 = withAutoPlay;
        ywa ywaVarA = a06.a.get();
        ywaVarA.g = this.C0;
        ywaVarA.h = this.D0;
        ywaVarA.l = getController();
        ywaVarA.j = withAutoPlay;
        setController(ywaVarA.a());
    }

    public OneMeDraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.B0 = getClass().getName();
        this.C0 = new qcc();
        this.D0 = new o5(3, this);
        setupNewController(false);
    }
}
