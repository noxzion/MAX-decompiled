package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.EglBase;
import org.webrtc.PeerConnectionFactory;
import org.xmlpull.v1.XmlPullParserException;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class bf3 {
    public static final int[] d = {0, 4, 8};
    public static final SparseIntArray e;
    public static final SparseIntArray f;
    public final HashMap a = new HashMap();
    public final boolean b = true;
    public final HashMap c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f = sparseIntArray2;
        sparseIntArray.append(gwb.Constraint_layout_constraintLeft_toLeftOf, 25);
        sparseIntArray.append(gwb.Constraint_layout_constraintLeft_toRightOf, 26);
        sparseIntArray.append(gwb.Constraint_layout_constraintRight_toLeftOf, 29);
        sparseIntArray.append(gwb.Constraint_layout_constraintRight_toRightOf, 30);
        sparseIntArray.append(gwb.Constraint_layout_constraintTop_toTopOf, 36);
        sparseIntArray.append(gwb.Constraint_layout_constraintTop_toBottomOf, 35);
        sparseIntArray.append(gwb.Constraint_layout_constraintBottom_toTopOf, 4);
        sparseIntArray.append(gwb.Constraint_layout_constraintBottom_toBottomOf, 3);
        sparseIntArray.append(gwb.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        sparseIntArray.append(gwb.Constraint_layout_constraintBaseline_toTopOf, 91);
        sparseIntArray.append(gwb.Constraint_layout_constraintBaseline_toBottomOf, 92);
        sparseIntArray.append(gwb.Constraint_layout_editor_absoluteX, 6);
        sparseIntArray.append(gwb.Constraint_layout_editor_absoluteY, 7);
        sparseIntArray.append(gwb.Constraint_layout_constraintGuide_begin, 17);
        sparseIntArray.append(gwb.Constraint_layout_constraintGuide_end, 18);
        sparseIntArray.append(gwb.Constraint_layout_constraintGuide_percent, 19);
        sparseIntArray.append(gwb.Constraint_guidelineUseRtl, 99);
        sparseIntArray.append(gwb.Constraint_android_orientation, 27);
        sparseIntArray.append(gwb.Constraint_layout_constraintStart_toEndOf, 32);
        sparseIntArray.append(gwb.Constraint_layout_constraintStart_toStartOf, 33);
        sparseIntArray.append(gwb.Constraint_layout_constraintEnd_toStartOf, 10);
        sparseIntArray.append(gwb.Constraint_layout_constraintEnd_toEndOf, 9);
        sparseIntArray.append(gwb.Constraint_layout_goneMarginLeft, 13);
        sparseIntArray.append(gwb.Constraint_layout_goneMarginTop, 16);
        sparseIntArray.append(gwb.Constraint_layout_goneMarginRight, 14);
        sparseIntArray.append(gwb.Constraint_layout_goneMarginBottom, 11);
        sparseIntArray.append(gwb.Constraint_layout_goneMarginStart, 15);
        sparseIntArray.append(gwb.Constraint_layout_goneMarginEnd, 12);
        sparseIntArray.append(gwb.Constraint_layout_constraintVertical_weight, 40);
        sparseIntArray.append(gwb.Constraint_layout_constraintHorizontal_weight, 39);
        sparseIntArray.append(gwb.Constraint_layout_constraintHorizontal_chainStyle, 41);
        sparseIntArray.append(gwb.Constraint_layout_constraintVertical_chainStyle, 42);
        sparseIntArray.append(gwb.Constraint_layout_constraintHorizontal_bias, 20);
        sparseIntArray.append(gwb.Constraint_layout_constraintVertical_bias, 37);
        sparseIntArray.append(gwb.Constraint_layout_constraintDimensionRatio, 5);
        sparseIntArray.append(gwb.Constraint_layout_constraintLeft_creator, 87);
        sparseIntArray.append(gwb.Constraint_layout_constraintTop_creator, 87);
        sparseIntArray.append(gwb.Constraint_layout_constraintRight_creator, 87);
        sparseIntArray.append(gwb.Constraint_layout_constraintBottom_creator, 87);
        sparseIntArray.append(gwb.Constraint_layout_constraintBaseline_creator, 87);
        sparseIntArray.append(gwb.Constraint_android_layout_marginLeft, 24);
        sparseIntArray.append(gwb.Constraint_android_layout_marginRight, 28);
        sparseIntArray.append(gwb.Constraint_android_layout_marginStart, 31);
        sparseIntArray.append(gwb.Constraint_android_layout_marginEnd, 8);
        sparseIntArray.append(gwb.Constraint_android_layout_marginTop, 34);
        sparseIntArray.append(gwb.Constraint_android_layout_marginBottom, 2);
        sparseIntArray.append(gwb.Constraint_android_layout_width, 23);
        sparseIntArray.append(gwb.Constraint_android_layout_height, 21);
        sparseIntArray.append(gwb.Constraint_layout_constraintWidth, 95);
        sparseIntArray.append(gwb.Constraint_layout_constraintHeight, 96);
        sparseIntArray.append(gwb.Constraint_android_visibility, 22);
        sparseIntArray.append(gwb.Constraint_android_alpha, 43);
        sparseIntArray.append(gwb.Constraint_android_elevation, 44);
        sparseIntArray.append(gwb.Constraint_android_rotationX, 45);
        sparseIntArray.append(gwb.Constraint_android_rotationY, 46);
        sparseIntArray.append(gwb.Constraint_android_rotation, 60);
        sparseIntArray.append(gwb.Constraint_android_scaleX, 47);
        sparseIntArray.append(gwb.Constraint_android_scaleY, 48);
        sparseIntArray.append(gwb.Constraint_android_transformPivotX, 49);
        sparseIntArray.append(gwb.Constraint_android_transformPivotY, 50);
        sparseIntArray.append(gwb.Constraint_android_translationX, 51);
        sparseIntArray.append(gwb.Constraint_android_translationY, 52);
        sparseIntArray.append(gwb.Constraint_android_translationZ, 53);
        sparseIntArray.append(gwb.Constraint_layout_constraintWidth_default, 54);
        sparseIntArray.append(gwb.Constraint_layout_constraintHeight_default, 55);
        sparseIntArray.append(gwb.Constraint_layout_constraintWidth_max, 56);
        sparseIntArray.append(gwb.Constraint_layout_constraintHeight_max, 57);
        sparseIntArray.append(gwb.Constraint_layout_constraintWidth_min, 58);
        sparseIntArray.append(gwb.Constraint_layout_constraintHeight_min, 59);
        sparseIntArray.append(gwb.Constraint_layout_constraintCircle, 61);
        sparseIntArray.append(gwb.Constraint_layout_constraintCircleRadius, 62);
        sparseIntArray.append(gwb.Constraint_layout_constraintCircleAngle, 63);
        sparseIntArray.append(gwb.Constraint_animateRelativeTo, 64);
        sparseIntArray.append(gwb.Constraint_transitionEasing, 65);
        sparseIntArray.append(gwb.Constraint_drawPath, 66);
        sparseIntArray.append(gwb.Constraint_transitionPathRotate, 67);
        sparseIntArray.append(gwb.Constraint_motionStagger, 79);
        sparseIntArray.append(gwb.Constraint_android_id, 38);
        sparseIntArray.append(gwb.Constraint_motionProgress, 68);
        sparseIntArray.append(gwb.Constraint_layout_constraintWidth_percent, 69);
        sparseIntArray.append(gwb.Constraint_layout_constraintHeight_percent, 70);
        sparseIntArray.append(gwb.Constraint_layout_wrapBehaviorInParent, 97);
        sparseIntArray.append(gwb.Constraint_chainUseRtl, 71);
        sparseIntArray.append(gwb.Constraint_barrierDirection, 72);
        sparseIntArray.append(gwb.Constraint_barrierMargin, 73);
        sparseIntArray.append(gwb.Constraint_constraint_referenced_ids, 74);
        sparseIntArray.append(gwb.Constraint_barrierAllowsGoneWidgets, 75);
        sparseIntArray.append(gwb.Constraint_pathMotionArc, 76);
        sparseIntArray.append(gwb.Constraint_layout_constraintTag, 77);
        sparseIntArray.append(gwb.Constraint_visibilityMode, 78);
        sparseIntArray.append(gwb.Constraint_layout_constrainedWidth, 80);
        sparseIntArray.append(gwb.Constraint_layout_constrainedHeight, 81);
        sparseIntArray.append(gwb.Constraint_polarRelativeTo, 82);
        sparseIntArray.append(gwb.Constraint_transformPivotTarget, 83);
        sparseIntArray.append(gwb.Constraint_quantizeMotionSteps, 84);
        sparseIntArray.append(gwb.Constraint_quantizeMotionPhase, 85);
        sparseIntArray.append(gwb.Constraint_quantizeMotionInterpolator, 86);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_editor_absoluteY, 6);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_editor_absoluteY, 7);
        sparseIntArray2.append(gwb.ConstraintOverride_android_orientation, 27);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_goneMarginLeft, 13);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_goneMarginTop, 16);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_goneMarginRight, 14);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_goneMarginBottom, 11);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_goneMarginStart, 15);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_goneMarginEnd, 12);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintVertical_weight, 40);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintVertical_bias, 37);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintDimensionRatio, 5);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintLeft_creator, 87);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintTop_creator, 87);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintRight_creator, 87);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintBottom_creator, 87);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintBaseline_creator, 87);
        sparseIntArray2.append(gwb.ConstraintOverride_android_layout_marginLeft, 24);
        sparseIntArray2.append(gwb.ConstraintOverride_android_layout_marginRight, 28);
        sparseIntArray2.append(gwb.ConstraintOverride_android_layout_marginStart, 31);
        sparseIntArray2.append(gwb.ConstraintOverride_android_layout_marginEnd, 8);
        sparseIntArray2.append(gwb.ConstraintOverride_android_layout_marginTop, 34);
        sparseIntArray2.append(gwb.ConstraintOverride_android_layout_marginBottom, 2);
        sparseIntArray2.append(gwb.ConstraintOverride_android_layout_width, 23);
        sparseIntArray2.append(gwb.ConstraintOverride_android_layout_height, 21);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintWidth, 95);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintHeight, 96);
        sparseIntArray2.append(gwb.ConstraintOverride_android_visibility, 22);
        sparseIntArray2.append(gwb.ConstraintOverride_android_alpha, 43);
        sparseIntArray2.append(gwb.ConstraintOverride_android_elevation, 44);
        sparseIntArray2.append(gwb.ConstraintOverride_android_rotationX, 45);
        sparseIntArray2.append(gwb.ConstraintOverride_android_rotationY, 46);
        sparseIntArray2.append(gwb.ConstraintOverride_android_rotation, 60);
        sparseIntArray2.append(gwb.ConstraintOverride_android_scaleX, 47);
        sparseIntArray2.append(gwb.ConstraintOverride_android_scaleY, 48);
        sparseIntArray2.append(gwb.ConstraintOverride_android_transformPivotX, 49);
        sparseIntArray2.append(gwb.ConstraintOverride_android_transformPivotY, 50);
        sparseIntArray2.append(gwb.ConstraintOverride_android_translationX, 51);
        sparseIntArray2.append(gwb.ConstraintOverride_android_translationY, 52);
        sparseIntArray2.append(gwb.ConstraintOverride_android_translationZ, 53);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintWidth_default, 54);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintHeight_default, 55);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintWidth_max, 56);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintHeight_max, 57);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintWidth_min, 58);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintHeight_min, 59);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintCircleRadius, 62);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintCircleAngle, 63);
        sparseIntArray2.append(gwb.ConstraintOverride_animateRelativeTo, 64);
        sparseIntArray2.append(gwb.ConstraintOverride_transitionEasing, 65);
        sparseIntArray2.append(gwb.ConstraintOverride_drawPath, 66);
        sparseIntArray2.append(gwb.ConstraintOverride_transitionPathRotate, 67);
        sparseIntArray2.append(gwb.ConstraintOverride_motionStagger, 79);
        sparseIntArray2.append(gwb.ConstraintOverride_android_id, 38);
        sparseIntArray2.append(gwb.ConstraintOverride_motionTarget, 98);
        sparseIntArray2.append(gwb.ConstraintOverride_motionProgress, 68);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintWidth_percent, 69);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintHeight_percent, 70);
        sparseIntArray2.append(gwb.ConstraintOverride_chainUseRtl, 71);
        sparseIntArray2.append(gwb.ConstraintOverride_barrierDirection, 72);
        sparseIntArray2.append(gwb.ConstraintOverride_barrierMargin, 73);
        sparseIntArray2.append(gwb.ConstraintOverride_constraint_referenced_ids, 74);
        sparseIntArray2.append(gwb.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        sparseIntArray2.append(gwb.ConstraintOverride_pathMotionArc, 76);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constraintTag, 77);
        sparseIntArray2.append(gwb.ConstraintOverride_visibilityMode, 78);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constrainedWidth, 80);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_constrainedHeight, 81);
        sparseIntArray2.append(gwb.ConstraintOverride_polarRelativeTo, 82);
        sparseIntArray2.append(gwb.ConstraintOverride_transformPivotTarget, 83);
        sparseIntArray2.append(gwb.ConstraintOverride_quantizeMotionSteps, 84);
        sparseIntArray2.append(gwb.ConstraintOverride_quantizeMotionPhase, 85);
        sparseIntArray2.append(gwb.ConstraintOverride_quantizeMotionInterpolator, 86);
        sparseIntArray2.append(gwb.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    public static int[] e(Barrier barrier, String str) throws IllegalAccessException, IllegalArgumentException {
        int iIntValue;
        HashMap map;
        String[] strArrSplit = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            Object obj = null;
            try {
                iIntValue = lpb.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) barrier.getParent();
                constraintLayout.getClass();
                if ((strTrim instanceof String) && (map = constraintLayout.E0) != null && map.containsKey(strTrim)) {
                    obj = constraintLayout.E0.get(strTrim);
                }
                if (obj != null && (obj instanceof Integer)) {
                    iIntValue = ((Integer) obj).intValue();
                }
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:124:0x0509. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0077. Please report as an issue. */
    public static we3 f(Context context, AttributeSet attributeSet, boolean z) {
        int i;
        int i2;
        we3 we3Var = new we3();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? gwb.ConstraintOverride : gwb.Constraint);
        int[] iArr = d;
        SparseIntArray sparseIntArray = e;
        String[] strArr = pfa.a;
        ze3 ze3Var = we3Var.b;
        af3 af3Var = we3Var.e;
        ye3 ye3Var = we3Var.c;
        xe3 xe3Var = we3Var.d;
        int i3 = 3;
        if (z) {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            ve3 ve3Var = new ve3();
            ve3Var.a = new int[10];
            ve3Var.b = new int[10];
            ve3Var.c = 0;
            ve3Var.d = new int[10];
            ve3Var.e = new float[10];
            ve3Var.f = 0;
            ve3Var.g = new int[5];
            ve3Var.h = new String[5];
            ve3Var.i = 0;
            ve3Var.j = new int[4];
            ve3Var.k = new boolean[4];
            ve3Var.l = 0;
            ye3Var.getClass();
            xe3Var.getClass();
            ze3Var.getClass();
            af3Var.getClass();
            int i4 = 0;
            while (i4 < indexCount) {
                int index = typedArrayObtainStyledAttributes.getIndex(i4);
                switch (f.get(index)) {
                    case 2:
                        ve3Var.b(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.I));
                        i2 = 1;
                        break;
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case 32:
                    case 33:
                    case 35:
                    case 36:
                    case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    default:
                        Integer.toHexString(index);
                        sparseIntArray.get(index);
                        i2 = 1;
                        break;
                    case 5:
                        ve3Var.c(5, typedArrayObtainStyledAttributes.getString(index));
                        i2 = 1;
                        break;
                    case 6:
                        ve3Var.b(6, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, xe3Var.C));
                        i2 = 1;
                        break;
                    case 7:
                        ve3Var.b(7, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, xe3Var.D));
                        i2 = 1;
                        break;
                    case 8:
                        ve3Var.b(8, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.J));
                        i2 = 1;
                        break;
                    case 11:
                        ve3Var.b(11, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.P));
                        i2 = 1;
                        break;
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        ve3Var.b(12, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.Q));
                        i2 = 1;
                        break;
                    case 13:
                        ve3Var.b(13, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.M));
                        i2 = 1;
                        break;
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        ve3Var.b(14, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.O));
                        i2 = 1;
                        break;
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        ve3Var.b(15, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.R));
                        i2 = 1;
                        break;
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        ve3Var.b(16, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.N));
                        i2 = 1;
                        break;
                    case LangUtils.HASH_SEED /* 17 */:
                        ve3Var.b(17, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, xe3Var.d));
                        i2 = 1;
                        break;
                    case 18:
                        ve3Var.b(18, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, xe3Var.e));
                        i2 = 1;
                        break;
                    case 19:
                        ve3Var.a(19, typedArrayObtainStyledAttributes.getFloat(index, xe3Var.f));
                        i2 = 1;
                        break;
                    case 20:
                        ve3Var.a(20, typedArrayObtainStyledAttributes.getFloat(index, xe3Var.w));
                        i2 = 1;
                        break;
                    case 21:
                        ve3Var.b(21, typedArrayObtainStyledAttributes.getLayoutDimension(index, xe3Var.c));
                        i2 = 1;
                        break;
                    case 22:
                        ve3Var.b(22, iArr[typedArrayObtainStyledAttributes.getInt(index, ze3Var.a)]);
                        i2 = 1;
                        break;
                    case 23:
                        ve3Var.b(23, typedArrayObtainStyledAttributes.getLayoutDimension(index, xe3Var.b));
                        i2 = 1;
                        break;
                    case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                        ve3Var.b(24, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.F));
                        i2 = 1;
                        break;
                    case 27:
                        ve3Var.b(27, typedArrayObtainStyledAttributes.getInt(index, xe3Var.E));
                        i2 = 1;
                        break;
                    case 28:
                        ve3Var.b(28, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.G));
                        i2 = 1;
                        break;
                    case 31:
                        ve3Var.b(31, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.K));
                        i2 = 1;
                        break;
                    case 34:
                        ve3Var.b(34, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.H));
                        i2 = 1;
                        break;
                    case LangUtils.HASH_OFFSET /* 37 */:
                        ve3Var.a(37, typedArrayObtainStyledAttributes.getFloat(index, xe3Var.x));
                        i2 = 1;
                        break;
                    case 38:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, we3Var.a);
                        we3Var.a = resourceId;
                        ve3Var.b(38, resourceId);
                        i2 = 1;
                        break;
                    case 39:
                        ve3Var.a(39, typedArrayObtainStyledAttributes.getFloat(index, xe3Var.U));
                        i2 = 1;
                        break;
                    case SavedMessagesIconDrawable.SMALL_SIZE /* 40 */:
                        ve3Var.a(40, typedArrayObtainStyledAttributes.getFloat(index, xe3Var.T));
                        i2 = 1;
                        break;
                    case 41:
                        ve3Var.b(41, typedArrayObtainStyledAttributes.getInt(index, xe3Var.V));
                        i2 = 1;
                        break;
                    case 42:
                        ve3Var.b(42, typedArrayObtainStyledAttributes.getInt(index, xe3Var.W));
                        i2 = 1;
                        break;
                    case 43:
                        ve3Var.a(43, typedArrayObtainStyledAttributes.getFloat(index, ze3Var.c));
                        i2 = 1;
                        break;
                    case 44:
                        ve3Var.d(44, true);
                        ve3Var.a(44, typedArrayObtainStyledAttributes.getDimension(index, af3Var.m));
                        i2 = 1;
                        break;
                    case 45:
                        ve3Var.a(45, typedArrayObtainStyledAttributes.getFloat(index, af3Var.b));
                        i2 = 1;
                        break;
                    case 46:
                        ve3Var.a(46, typedArrayObtainStyledAttributes.getFloat(index, af3Var.c));
                        i2 = 1;
                        break;
                    case 47:
                        ve3Var.a(47, typedArrayObtainStyledAttributes.getFloat(index, af3Var.d));
                        i2 = 1;
                        break;
                    case 48:
                        ve3Var.a(48, typedArrayObtainStyledAttributes.getFloat(index, af3Var.e));
                        i2 = 1;
                        break;
                    case 49:
                        ve3Var.a(49, typedArrayObtainStyledAttributes.getDimension(index, af3Var.f));
                        i2 = 1;
                        break;
                    case 50:
                        ve3Var.a(50, typedArrayObtainStyledAttributes.getDimension(index, af3Var.g));
                        i2 = 1;
                        break;
                    case 51:
                        ve3Var.a(51, typedArrayObtainStyledAttributes.getDimension(index, af3Var.i));
                        i2 = 1;
                        break;
                    case 52:
                        ve3Var.a(52, typedArrayObtainStyledAttributes.getDimension(index, af3Var.j));
                        i2 = 1;
                        break;
                    case 53:
                        ve3Var.a(53, typedArrayObtainStyledAttributes.getDimension(index, af3Var.k));
                        i2 = 1;
                        break;
                    case 54:
                        ve3Var.b(54, typedArrayObtainStyledAttributes.getInt(index, xe3Var.X));
                        i2 = 1;
                        break;
                    case 55:
                        ve3Var.b(55, typedArrayObtainStyledAttributes.getInt(index, xe3Var.Y));
                        i2 = 1;
                        break;
                    case 56:
                        ve3Var.b(56, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.Z));
                        i2 = 1;
                        break;
                    case 57:
                        ve3Var.b(57, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.a0));
                        i2 = 1;
                        break;
                    case 58:
                        ve3Var.b(58, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.b0));
                        i2 = 1;
                        break;
                    case 59:
                        ve3Var.b(59, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.c0));
                        i2 = 1;
                        break;
                    case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                        ve3Var.a(60, typedArrayObtainStyledAttributes.getFloat(index, af3Var.a));
                        i2 = 1;
                        break;
                    case 62:
                        ve3Var.b(62, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.A));
                        i2 = 1;
                        break;
                    case 63:
                        ve3Var.a(63, typedArrayObtainStyledAttributes.getFloat(index, xe3Var.B));
                        i2 = 1;
                        break;
                    case EglBase.EGL_OPENGL_ES3_BIT /* 64 */:
                        ve3Var.b(64, i(typedArrayObtainStyledAttributes, index, ye3Var.a));
                        i2 = 1;
                        break;
                    case 65:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            ve3Var.c(65, typedArrayObtainStyledAttributes.getString(index));
                        } else {
                            ve3Var.c(65, strArr[typedArrayObtainStyledAttributes.getInteger(index, 0)]);
                        }
                        i2 = 1;
                        break;
                    case 66:
                        ve3Var.b(66, typedArrayObtainStyledAttributes.getInt(index, 0));
                        i2 = 1;
                        break;
                    case 67:
                        ve3Var.a(67, typedArrayObtainStyledAttributes.getFloat(index, ye3Var.e));
                        i2 = 1;
                        break;
                    case 68:
                        ve3Var.a(68, typedArrayObtainStyledAttributes.getFloat(index, ze3Var.d));
                        i2 = 1;
                        break;
                    case 69:
                        ve3Var.a(69, typedArrayObtainStyledAttributes.getFloat(index, 1.0f));
                        i2 = 1;
                        break;
                    case 70:
                        ve3Var.a(70, typedArrayObtainStyledAttributes.getFloat(index, 1.0f));
                        i2 = 1;
                        break;
                    case 71:
                        i2 = 1;
                        break;
                    case 72:
                        ve3Var.b(72, typedArrayObtainStyledAttributes.getInt(index, xe3Var.f0));
                        i2 = 1;
                        break;
                    case 73:
                        ve3Var.b(73, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.g0));
                        i2 = 1;
                        break;
                    case 74:
                        ve3Var.c(74, typedArrayObtainStyledAttributes.getString(index));
                        i2 = 1;
                        break;
                    case 75:
                        ve3Var.d(75, typedArrayObtainStyledAttributes.getBoolean(index, xe3Var.n0));
                        i2 = 1;
                        break;
                    case 76:
                        ve3Var.b(76, typedArrayObtainStyledAttributes.getInt(index, ye3Var.c));
                        i2 = 1;
                        break;
                    case 77:
                        ve3Var.c(77, typedArrayObtainStyledAttributes.getString(index));
                        i2 = 1;
                        break;
                    case 78:
                        ve3Var.b(78, typedArrayObtainStyledAttributes.getInt(index, ze3Var.b));
                        i2 = 1;
                        break;
                    case 79:
                        ve3Var.a(79, typedArrayObtainStyledAttributes.getFloat(index, ye3Var.d));
                        i2 = 1;
                        break;
                    case 80:
                        ve3Var.d(80, typedArrayObtainStyledAttributes.getBoolean(index, xe3Var.l0));
                        i2 = 1;
                        break;
                    case 81:
                        ve3Var.d(81, typedArrayObtainStyledAttributes.getBoolean(index, xe3Var.m0));
                        i2 = 1;
                        break;
                    case 82:
                        ve3Var.b(82, typedArrayObtainStyledAttributes.getInteger(index, ye3Var.b));
                        i2 = 1;
                        break;
                    case 83:
                        ve3Var.b(83, i(typedArrayObtainStyledAttributes, index, af3Var.h));
                        i2 = 1;
                        break;
                    case 84:
                        ve3Var.b(84, typedArrayObtainStyledAttributes.getInteger(index, ye3Var.g));
                        i2 = 1;
                        break;
                    case 85:
                        ve3Var.a(85, typedArrayObtainStyledAttributes.getFloat(index, ye3Var.f));
                        i2 = 1;
                        break;
                    case 86:
                        int i5 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i5 == 1) {
                            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            ye3Var.i = resourceId2;
                            ve3Var.b(89, resourceId2);
                            if (ye3Var.i != -1) {
                                ve3Var.b(88, -2);
                            }
                        } else if (i5 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            ye3Var.h = string;
                            ve3Var.c(90, string);
                            if (ye3Var.h.indexOf("/") > 0) {
                                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                ye3Var.i = resourceId3;
                                ve3Var.b(89, resourceId3);
                                ve3Var.b(88, -2);
                            } else {
                                ve3Var.b(88, -1);
                            }
                        } else {
                            ve3Var.b(88, typedArrayObtainStyledAttributes.getInteger(index, ye3Var.i));
                        }
                        i2 = 1;
                        break;
                    case 87:
                        Integer.toHexString(index);
                        sparseIntArray.get(index);
                        i2 = 1;
                        break;
                    case 93:
                        ve3Var.b(93, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.L));
                        i2 = 1;
                        break;
                    case 94:
                        ve3Var.b(94, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, xe3Var.S));
                        i2 = 1;
                        break;
                    case 95:
                        j(ve3Var, typedArrayObtainStyledAttributes, index, 0);
                        i2 = 1;
                        break;
                    case 96:
                        j(ve3Var, typedArrayObtainStyledAttributes, index, 1);
                        i2 = 1;
                        break;
                    case 97:
                        ve3Var.b(97, typedArrayObtainStyledAttributes.getInt(index, xe3Var.o0));
                        i2 = 1;
                        break;
                    case 98:
                        int i6 = k69.K0;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == i3) {
                            typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            we3Var.a = typedArrayObtainStyledAttributes.getResourceId(index, we3Var.a);
                        }
                        i2 = 1;
                        break;
                    case 99:
                        ve3Var.d(99, typedArrayObtainStyledAttributes.getBoolean(index, xe3Var.g));
                        i2 = 1;
                        break;
                }
                i4 += i2;
                i3 = 3;
            }
        } else {
            int indexCount2 = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount2; i7 += i) {
                int index2 = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index2 != gwb.Constraint_android_id && gwb.Constraint_android_layout_marginStart != index2 && gwb.Constraint_android_layout_marginEnd != index2) {
                    ye3Var.getClass();
                    xe3Var.getClass();
                    ze3Var.getClass();
                    af3Var.getClass();
                }
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        xe3Var.p = i(typedArrayObtainStyledAttributes, index2, xe3Var.p);
                        i = 1;
                        break;
                    case 2:
                        xe3Var.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.I);
                        i = 1;
                        break;
                    case 3:
                        xe3Var.o = i(typedArrayObtainStyledAttributes, index2, xe3Var.o);
                        i = 1;
                        break;
                    case 4:
                        xe3Var.n = i(typedArrayObtainStyledAttributes, index2, xe3Var.n);
                        i = 1;
                        break;
                    case 5:
                        xe3Var.y = typedArrayObtainStyledAttributes.getString(index2);
                        i = 1;
                        break;
                    case 6:
                        xe3Var.C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, xe3Var.C);
                        i = 1;
                        break;
                    case 7:
                        xe3Var.D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, xe3Var.D);
                        i = 1;
                        break;
                    case 8:
                        xe3Var.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.J);
                        i = 1;
                        break;
                    case 9:
                        xe3Var.v = i(typedArrayObtainStyledAttributes, index2, xe3Var.v);
                        i = 1;
                        break;
                    case 10:
                        xe3Var.u = i(typedArrayObtainStyledAttributes, index2, xe3Var.u);
                        i = 1;
                        break;
                    case 11:
                        xe3Var.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.P);
                        i = 1;
                        break;
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        xe3Var.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.Q);
                        i = 1;
                        break;
                    case 13:
                        xe3Var.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.M);
                        i = 1;
                        break;
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        xe3Var.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.O);
                        i = 1;
                        break;
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        xe3Var.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.R);
                        i = 1;
                        break;
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        xe3Var.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.N);
                        i = 1;
                        break;
                    case LangUtils.HASH_SEED /* 17 */:
                        xe3Var.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, xe3Var.d);
                        i = 1;
                        break;
                    case 18:
                        xe3Var.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, xe3Var.e);
                        i = 1;
                        break;
                    case 19:
                        xe3Var.f = typedArrayObtainStyledAttributes.getFloat(index2, xe3Var.f);
                        i = 1;
                        break;
                    case 20:
                        xe3Var.w = typedArrayObtainStyledAttributes.getFloat(index2, xe3Var.w);
                        i = 1;
                        break;
                    case 21:
                        xe3Var.c = typedArrayObtainStyledAttributes.getLayoutDimension(index2, xe3Var.c);
                        i = 1;
                        break;
                    case 22:
                        int i8 = typedArrayObtainStyledAttributes.getInt(index2, ze3Var.a);
                        ze3Var.a = i8;
                        ze3Var.a = iArr[i8];
                        i = 1;
                        break;
                    case 23:
                        xe3Var.b = typedArrayObtainStyledAttributes.getLayoutDimension(index2, xe3Var.b);
                        i = 1;
                        break;
                    case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                        xe3Var.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.F);
                        i = 1;
                        break;
                    case 25:
                        xe3Var.h = i(typedArrayObtainStyledAttributes, index2, xe3Var.h);
                        i = 1;
                        break;
                    case 26:
                        xe3Var.i = i(typedArrayObtainStyledAttributes, index2, xe3Var.i);
                        i = 1;
                        break;
                    case 27:
                        xe3Var.E = typedArrayObtainStyledAttributes.getInt(index2, xe3Var.E);
                        i = 1;
                        break;
                    case 28:
                        xe3Var.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.G);
                        i = 1;
                        break;
                    case 29:
                        xe3Var.j = i(typedArrayObtainStyledAttributes, index2, xe3Var.j);
                        i = 1;
                        break;
                    case 30:
                        xe3Var.k = i(typedArrayObtainStyledAttributes, index2, xe3Var.k);
                        i = 1;
                        break;
                    case 31:
                        xe3Var.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.K);
                        i = 1;
                        break;
                    case 32:
                        xe3Var.s = i(typedArrayObtainStyledAttributes, index2, xe3Var.s);
                        i = 1;
                        break;
                    case 33:
                        xe3Var.t = i(typedArrayObtainStyledAttributes, index2, xe3Var.t);
                        i = 1;
                        break;
                    case 34:
                        xe3Var.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.H);
                        i = 1;
                        break;
                    case 35:
                        xe3Var.m = i(typedArrayObtainStyledAttributes, index2, xe3Var.m);
                        i = 1;
                        break;
                    case 36:
                        xe3Var.l = i(typedArrayObtainStyledAttributes, index2, xe3Var.l);
                        i = 1;
                        break;
                    case LangUtils.HASH_OFFSET /* 37 */:
                        xe3Var.x = typedArrayObtainStyledAttributes.getFloat(index2, xe3Var.x);
                        i = 1;
                        break;
                    case 38:
                        we3Var.a = typedArrayObtainStyledAttributes.getResourceId(index2, we3Var.a);
                        i = 1;
                        break;
                    case 39:
                        xe3Var.U = typedArrayObtainStyledAttributes.getFloat(index2, xe3Var.U);
                        i = 1;
                        break;
                    case SavedMessagesIconDrawable.SMALL_SIZE /* 40 */:
                        xe3Var.T = typedArrayObtainStyledAttributes.getFloat(index2, xe3Var.T);
                        i = 1;
                        break;
                    case 41:
                        xe3Var.V = typedArrayObtainStyledAttributes.getInt(index2, xe3Var.V);
                        i = 1;
                        break;
                    case 42:
                        xe3Var.W = typedArrayObtainStyledAttributes.getInt(index2, xe3Var.W);
                        i = 1;
                        break;
                    case 43:
                        ze3Var.c = typedArrayObtainStyledAttributes.getFloat(index2, ze3Var.c);
                        i = 1;
                        break;
                    case 44:
                        af3Var.l = true;
                        af3Var.m = typedArrayObtainStyledAttributes.getDimension(index2, af3Var.m);
                        i = 1;
                        break;
                    case 45:
                        af3Var.b = typedArrayObtainStyledAttributes.getFloat(index2, af3Var.b);
                        i = 1;
                        break;
                    case 46:
                        af3Var.c = typedArrayObtainStyledAttributes.getFloat(index2, af3Var.c);
                        i = 1;
                        break;
                    case 47:
                        af3Var.d = typedArrayObtainStyledAttributes.getFloat(index2, af3Var.d);
                        i = 1;
                        break;
                    case 48:
                        af3Var.e = typedArrayObtainStyledAttributes.getFloat(index2, af3Var.e);
                        i = 1;
                        break;
                    case 49:
                        af3Var.f = typedArrayObtainStyledAttributes.getDimension(index2, af3Var.f);
                        i = 1;
                        break;
                    case 50:
                        af3Var.g = typedArrayObtainStyledAttributes.getDimension(index2, af3Var.g);
                        i = 1;
                        break;
                    case 51:
                        af3Var.i = typedArrayObtainStyledAttributes.getDimension(index2, af3Var.i);
                        i = 1;
                        break;
                    case 52:
                        af3Var.j = typedArrayObtainStyledAttributes.getDimension(index2, af3Var.j);
                        i = 1;
                        break;
                    case 53:
                        af3Var.k = typedArrayObtainStyledAttributes.getDimension(index2, af3Var.k);
                        i = 1;
                        break;
                    case 54:
                        xe3Var.X = typedArrayObtainStyledAttributes.getInt(index2, xe3Var.X);
                        i = 1;
                        break;
                    case 55:
                        xe3Var.Y = typedArrayObtainStyledAttributes.getInt(index2, xe3Var.Y);
                        i = 1;
                        break;
                    case 56:
                        xe3Var.Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.Z);
                        i = 1;
                        break;
                    case 57:
                        xe3Var.a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.a0);
                        i = 1;
                        break;
                    case 58:
                        xe3Var.b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.b0);
                        i = 1;
                        break;
                    case 59:
                        xe3Var.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.c0);
                        i = 1;
                        break;
                    case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                        af3Var.a = typedArrayObtainStyledAttributes.getFloat(index2, af3Var.a);
                        i = 1;
                        break;
                    case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                        xe3Var.z = i(typedArrayObtainStyledAttributes, index2, xe3Var.z);
                        i = 1;
                        break;
                    case 62:
                        xe3Var.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.A);
                        i = 1;
                        break;
                    case 63:
                        xe3Var.B = typedArrayObtainStyledAttributes.getFloat(index2, xe3Var.B);
                        i = 1;
                        break;
                    case EglBase.EGL_OPENGL_ES3_BIT /* 64 */:
                        ye3Var.a = i(typedArrayObtainStyledAttributes, index2, ye3Var.a);
                        i = 1;
                        break;
                    case 65:
                        if (typedArrayObtainStyledAttributes.peekValue(index2).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index2);
                            ye3Var.getClass();
                        } else {
                            String str = strArr[typedArrayObtainStyledAttributes.getInteger(index2, 0)];
                            ye3Var.getClass();
                        }
                        i = 1;
                        break;
                    case 66:
                        typedArrayObtainStyledAttributes.getInt(index2, 0);
                        ye3Var.getClass();
                        i = 1;
                        break;
                    case 67:
                        ye3Var.e = typedArrayObtainStyledAttributes.getFloat(index2, ye3Var.e);
                        i = 1;
                        break;
                    case 68:
                        ze3Var.d = typedArrayObtainStyledAttributes.getFloat(index2, ze3Var.d);
                        i = 1;
                        break;
                    case 69:
                        xe3Var.d0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        i = 1;
                        break;
                    case 70:
                        xe3Var.e0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        i = 1;
                        break;
                    case 71:
                        i = 1;
                        break;
                    case 72:
                        xe3Var.f0 = typedArrayObtainStyledAttributes.getInt(index2, xe3Var.f0);
                        i = 1;
                        break;
                    case 73:
                        xe3Var.g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.g0);
                        i = 1;
                        break;
                    case 74:
                        xe3Var.j0 = typedArrayObtainStyledAttributes.getString(index2);
                        i = 1;
                        break;
                    case 75:
                        xe3Var.n0 = typedArrayObtainStyledAttributes.getBoolean(index2, xe3Var.n0);
                        i = 1;
                        break;
                    case 76:
                        ye3Var.c = typedArrayObtainStyledAttributes.getInt(index2, ye3Var.c);
                        i = 1;
                        break;
                    case 77:
                        xe3Var.k0 = typedArrayObtainStyledAttributes.getString(index2);
                        i = 1;
                        break;
                    case 78:
                        ze3Var.b = typedArrayObtainStyledAttributes.getInt(index2, ze3Var.b);
                        i = 1;
                        break;
                    case 79:
                        ye3Var.d = typedArrayObtainStyledAttributes.getFloat(index2, ye3Var.d);
                        i = 1;
                        break;
                    case 80:
                        xe3Var.l0 = typedArrayObtainStyledAttributes.getBoolean(index2, xe3Var.l0);
                        i = 1;
                        break;
                    case 81:
                        xe3Var.m0 = typedArrayObtainStyledAttributes.getBoolean(index2, xe3Var.m0);
                        i = 1;
                        break;
                    case 82:
                        ye3Var.b = typedArrayObtainStyledAttributes.getInteger(index2, ye3Var.b);
                        i = 1;
                        break;
                    case 83:
                        af3Var.h = i(typedArrayObtainStyledAttributes, index2, af3Var.h);
                        i = 1;
                        break;
                    case 84:
                        ye3Var.g = typedArrayObtainStyledAttributes.getInteger(index2, ye3Var.g);
                        i = 1;
                        break;
                    case 85:
                        ye3Var.f = typedArrayObtainStyledAttributes.getFloat(index2, ye3Var.f);
                        i = 1;
                        break;
                    case 86:
                        int i9 = typedArrayObtainStyledAttributes.peekValue(index2).type;
                        if (i9 == 1) {
                            ye3Var.i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                        } else if (i9 == 3) {
                            String string2 = typedArrayObtainStyledAttributes.getString(index2);
                            ye3Var.h = string2;
                            if (string2.indexOf("/") > 0) {
                                ye3Var.i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                            }
                        } else {
                            typedArrayObtainStyledAttributes.getInteger(index2, ye3Var.i);
                        }
                        i = 1;
                        break;
                    case 87:
                        Integer.toHexString(index2);
                        sparseIntArray.get(index2);
                        i = 1;
                        break;
                    case 88:
                    case 89:
                    case 90:
                    default:
                        Integer.toHexString(index2);
                        sparseIntArray.get(index2);
                        i = 1;
                        break;
                    case 91:
                        xe3Var.q = i(typedArrayObtainStyledAttributes, index2, xe3Var.q);
                        i = 1;
                        break;
                    case 92:
                        xe3Var.r = i(typedArrayObtainStyledAttributes, index2, xe3Var.r);
                        i = 1;
                        break;
                    case 93:
                        xe3Var.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.L);
                        i = 1;
                        break;
                    case 94:
                        xe3Var.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, xe3Var.S);
                        i = 1;
                        break;
                    case 95:
                        j(xe3Var, typedArrayObtainStyledAttributes, index2, 0);
                        i = 1;
                        break;
                    case 96:
                        j(xe3Var, typedArrayObtainStyledAttributes, index2, 1);
                        i = 1;
                        break;
                    case 97:
                        xe3Var.o0 = typedArrayObtainStyledAttributes.getInt(index2, xe3Var.o0);
                        i = 1;
                        break;
                }
            }
            if (xe3Var.j0 != null) {
                xe3Var.i0 = null;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return we3Var;
    }

    public static int i(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void j(java.lang.Object r7, android.content.res.TypedArray r8, int r9, int r10) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf3.j(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    public static void k(re3 re3Var, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i = -1;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                i = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                i = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f2 = Float.parseFloat(strSubstring3);
                        float f3 = Float.parseFloat(strSubstring4);
                        if (f2 > 0.0f && f3 > 0.0f) {
                            if (i == 1) {
                                Math.abs(f3 / f2);
                            } else {
                                Math.abs(f2 / f3);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        re3Var.G = str;
    }

    public static String l(int i) {
        switch (i) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public final void a(ConstraintLayout constraintLayout) {
        b(constraintLayout);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public final void b(ConstraintLayout constraintLayout) {
        int i = 1;
        int childCount = constraintLayout.getChildCount();
        HashMap map = this.c;
        HashSet hashSet = new HashSet(map.keySet());
        for (int i2 = 0; i2 < childCount; i2 += i) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!map.containsKey(Integer.valueOf(id))) {
                try {
                    childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                }
            } else {
                if (this.b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1 && map.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    we3 we3Var = (we3) map.get(Integer.valueOf(id));
                    if (we3Var != null) {
                        if (childAt instanceof Barrier) {
                            xe3 xe3Var = we3Var.d;
                            xe3Var.h0 = i;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.setType(xe3Var.f0);
                            barrier.setMargin(xe3Var.g0);
                            barrier.setAllowsGoneWidget(xe3Var.n0);
                            int[] iArr = xe3Var.i0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = xe3Var.j0;
                                if (str != null) {
                                    int[] iArrE = e(barrier, str);
                                    xe3Var.i0 = iArrE;
                                    barrier.setReferencedIds(iArrE);
                                }
                            }
                        }
                        re3 re3Var = (re3) childAt.getLayoutParams();
                        re3Var.a();
                        we3Var.a(re3Var);
                        HashMap map2 = we3Var.f;
                        Class<?> cls = childAt.getClass();
                        for (String strH : map2.keySet()) {
                            ne3 ne3Var = (ne3) map2.get(strH);
                            if (!ne3Var.a) {
                                strH = rf0.h("set", strH);
                            }
                            try {
                                switch (hr1.t(ne3Var.b)) {
                                    case 0:
                                        cls.getMethod(strH, Integer.TYPE).invoke(childAt, Integer.valueOf(ne3Var.c));
                                        break;
                                    case 1:
                                        cls.getMethod(strH, Float.TYPE).invoke(childAt, Float.valueOf(ne3Var.d));
                                        break;
                                    case 2:
                                        cls.getMethod(strH, Integer.TYPE).invoke(childAt, Integer.valueOf(ne3Var.g));
                                        break;
                                    case 3:
                                        Method method = cls.getMethod(strH, Drawable.class);
                                        ColorDrawable colorDrawable = new ColorDrawable();
                                        colorDrawable.setColor(ne3Var.g);
                                        method.invoke(childAt, colorDrawable);
                                        break;
                                    case 4:
                                        cls.getMethod(strH, CharSequence.class).invoke(childAt, ne3Var.e);
                                        break;
                                    case 5:
                                        cls.getMethod(strH, Boolean.TYPE).invoke(childAt, Boolean.valueOf(ne3Var.f));
                                        break;
                                    case 6:
                                        cls.getMethod(strH, Float.TYPE).invoke(childAt, Float.valueOf(ne3Var.d));
                                        break;
                                    case 7:
                                        cls.getMethod(strH, Integer.TYPE).invoke(childAt, Integer.valueOf(ne3Var.c));
                                        break;
                                }
                            } catch (IllegalAccessException e2) {
                                e2.printStackTrace();
                            } catch (NoSuchMethodException e3) {
                                e3.getMessage();
                            } catch (InvocationTargetException e4) {
                                e4.printStackTrace();
                            }
                        }
                        childAt.setLayoutParams(re3Var);
                        ze3 ze3Var = we3Var.b;
                        if (ze3Var.b == 0) {
                            childAt.setVisibility(ze3Var.a);
                        }
                        childAt.setAlpha(ze3Var.c);
                        af3 af3Var = we3Var.e;
                        childAt.setRotation(af3Var.a);
                        childAt.setRotationX(af3Var.b);
                        childAt.setRotationY(af3Var.c);
                        childAt.setScaleX(af3Var.d);
                        childAt.setScaleY(af3Var.e);
                        if (af3Var.h != -1) {
                            if (((View) childAt.getParent()).findViewById(af3Var.h) != null) {
                                float bottom = (r3.getBottom() + r3.getTop()) / 2.0f;
                                float right = (r3.getRight() + r3.getLeft()) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    childAt.setPivotX(right - childAt.getLeft());
                                    childAt.setPivotY(bottom - childAt.getTop());
                                }
                            }
                        } else {
                            if (!Float.isNaN(af3Var.f)) {
                                childAt.setPivotX(af3Var.f);
                            }
                            if (!Float.isNaN(af3Var.g)) {
                                childAt.setPivotY(af3Var.g);
                            }
                        }
                        childAt.setTranslationX(af3Var.i);
                        childAt.setTranslationY(af3Var.j);
                        childAt.setTranslationZ(af3Var.k);
                        if (af3Var.l) {
                            childAt.setElevation(af3Var.m);
                        }
                        i = 1;
                    }
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            we3 we3Var2 = (we3) map.get(num);
            if (we3Var2 != null) {
                xe3 xe3Var2 = we3Var2.d;
                if (xe3Var2.h0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    int[] iArr2 = xe3Var2.i0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = xe3Var2.j0;
                        if (str2 != null) {
                            int[] iArrE2 = e(barrier2, str2);
                            xe3Var2.i0 = iArrE2;
                            barrier2.setReferencedIds(iArrE2);
                        }
                    }
                    barrier2.setType(xe3Var2.f0);
                    barrier2.setMargin(xe3Var2.g0);
                    scd scdVar = ConstraintLayout.J0;
                    re3 re3Var2 = new re3(-2, -2);
                    barrier2.k();
                    we3Var2.a(re3Var2);
                    constraintLayout.addView(barrier2, re3Var2);
                }
                if (xe3Var2.a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    scd scdVar2 = ConstraintLayout.J0;
                    re3 re3Var3 = new re3(-2, -2);
                    we3Var2.a(re3Var3);
                    constraintLayout.addView(guideline, re3Var3);
                }
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = constraintLayout.getChildAt(i3);
            if (childAt2 instanceof pe3) {
                ((pe3) childAt2).f(constraintLayout);
            }
        }
    }

    public final void c(ConstraintLayout constraintLayout) {
        bf3 bf3Var = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map = bf3Var.c;
        map.clear();
        int i = 0;
        while (i < childCount) {
            View childAt = constraintLayout.getChildAt(i);
            re3 re3Var = (re3) childAt.getLayoutParams();
            int id = childAt.getId();
            if (bf3Var.b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id))) {
                map.put(Integer.valueOf(id), new we3());
            }
            we3 we3Var = (we3) map.get(Integer.valueOf(id));
            if (we3Var != null) {
                HashMap map2 = bf3Var.a;
                HashMap map3 = new HashMap();
                Class<?> cls = childAt.getClass();
                for (String str : map2.keySet()) {
                    ne3 ne3Var = (ne3) map2.get(str);
                    try {
                        if (str.equals("BackgroundColor")) {
                            map3.put(str, new ne3(ne3Var, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                        } else {
                            map3.put(str, new ne3(ne3Var, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException e2) {
                        e2.printStackTrace();
                    } catch (NoSuchMethodException e3) {
                        e3.printStackTrace();
                    } catch (InvocationTargetException e4) {
                        e4.printStackTrace();
                    }
                }
                we3Var.f = map3;
                we3Var.a = id;
                int i2 = re3Var.e;
                xe3 xe3Var = we3Var.d;
                xe3Var.h = i2;
                xe3Var.i = re3Var.f;
                xe3Var.j = re3Var.g;
                xe3Var.k = re3Var.h;
                xe3Var.l = re3Var.i;
                xe3Var.m = re3Var.j;
                xe3Var.n = re3Var.k;
                xe3Var.o = re3Var.l;
                xe3Var.p = re3Var.m;
                xe3Var.q = re3Var.n;
                xe3Var.r = re3Var.o;
                xe3Var.s = re3Var.s;
                xe3Var.t = re3Var.t;
                xe3Var.u = re3Var.u;
                xe3Var.v = re3Var.v;
                xe3Var.w = re3Var.E;
                xe3Var.x = re3Var.F;
                xe3Var.y = re3Var.G;
                xe3Var.z = re3Var.p;
                xe3Var.A = re3Var.q;
                xe3Var.B = re3Var.r;
                xe3Var.C = re3Var.T;
                xe3Var.D = re3Var.U;
                xe3Var.E = re3Var.V;
                xe3Var.f = re3Var.c;
                xe3Var.d = re3Var.a;
                xe3Var.e = re3Var.b;
                xe3Var.b = ((ViewGroup.MarginLayoutParams) re3Var).width;
                xe3Var.c = ((ViewGroup.MarginLayoutParams) re3Var).height;
                xe3Var.F = ((ViewGroup.MarginLayoutParams) re3Var).leftMargin;
                xe3Var.G = ((ViewGroup.MarginLayoutParams) re3Var).rightMargin;
                xe3Var.H = ((ViewGroup.MarginLayoutParams) re3Var).topMargin;
                xe3Var.I = ((ViewGroup.MarginLayoutParams) re3Var).bottomMargin;
                xe3Var.L = re3Var.D;
                xe3Var.T = re3Var.I;
                xe3Var.U = re3Var.H;
                xe3Var.W = re3Var.K;
                xe3Var.V = re3Var.J;
                xe3Var.l0 = re3Var.W;
                xe3Var.m0 = re3Var.X;
                xe3Var.X = re3Var.L;
                xe3Var.Y = re3Var.M;
                xe3Var.Z = re3Var.P;
                xe3Var.a0 = re3Var.Q;
                xe3Var.b0 = re3Var.N;
                xe3Var.c0 = re3Var.O;
                xe3Var.d0 = re3Var.R;
                xe3Var.e0 = re3Var.S;
                xe3Var.k0 = re3Var.Y;
                xe3Var.N = re3Var.x;
                xe3Var.P = re3Var.z;
                xe3Var.M = re3Var.w;
                xe3Var.O = re3Var.y;
                xe3Var.R = re3Var.A;
                xe3Var.Q = re3Var.B;
                xe3Var.S = re3Var.C;
                xe3Var.o0 = re3Var.Z;
                xe3Var.J = re3Var.getMarginEnd();
                xe3Var.K = re3Var.getMarginStart();
                int visibility = childAt.getVisibility();
                ze3 ze3Var = we3Var.b;
                ze3Var.a = visibility;
                ze3Var.c = childAt.getAlpha();
                float rotation = childAt.getRotation();
                af3 af3Var = we3Var.e;
                af3Var.a = rotation;
                af3Var.b = childAt.getRotationX();
                af3Var.c = childAt.getRotationY();
                af3Var.d = childAt.getScaleX();
                af3Var.e = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    af3Var.f = pivotX;
                    af3Var.g = pivotY;
                }
                af3Var.i = childAt.getTranslationX();
                af3Var.j = childAt.getTranslationY();
                af3Var.k = childAt.getTranslationZ();
                if (af3Var.l) {
                    af3Var.m = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    xe3Var.n0 = barrier.getAllowsGoneWidget();
                    xe3Var.i0 = barrier.getReferencedIds();
                    xe3Var.f0 = barrier.getType();
                    xe3Var.g0 = barrier.getMargin();
                }
            }
            i++;
            bf3Var = this;
        }
    }

    public final void d(int i, int i2, int i3, int i4) {
        HashMap map = this.c;
        if (!map.containsKey(Integer.valueOf(i))) {
            map.put(Integer.valueOf(i), new we3());
        }
        we3 we3Var = (we3) map.get(Integer.valueOf(i));
        if (we3Var == null) {
            return;
        }
        xe3 xe3Var = we3Var.d;
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    xe3Var.h = i3;
                    xe3Var.i = -1;
                    return;
                } else if (i4 == 2) {
                    xe3Var.i = i3;
                    xe3Var.h = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + l(i4) + " undefined");
                }
            case 2:
                if (i4 == 1) {
                    xe3Var.j = i3;
                    xe3Var.k = -1;
                    return;
                } else if (i4 == 2) {
                    xe3Var.k = i3;
                    xe3Var.j = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + l(i4) + " undefined");
                }
            case 3:
                if (i4 == 3) {
                    xe3Var.l = i3;
                    xe3Var.m = -1;
                    xe3Var.p = -1;
                    xe3Var.q = -1;
                    xe3Var.r = -1;
                    return;
                }
                if (i4 != 4) {
                    throw new IllegalArgumentException("right to " + l(i4) + " undefined");
                }
                xe3Var.m = i3;
                xe3Var.l = -1;
                xe3Var.p = -1;
                xe3Var.q = -1;
                xe3Var.r = -1;
                return;
            case 4:
                if (i4 == 4) {
                    xe3Var.o = i3;
                    xe3Var.n = -1;
                    xe3Var.p = -1;
                    xe3Var.q = -1;
                    xe3Var.r = -1;
                    return;
                }
                if (i4 != 3) {
                    throw new IllegalArgumentException("right to " + l(i4) + " undefined");
                }
                xe3Var.n = i3;
                xe3Var.o = -1;
                xe3Var.p = -1;
                xe3Var.q = -1;
                xe3Var.r = -1;
                return;
            case 5:
                if (i4 == 5) {
                    xe3Var.p = i3;
                    xe3Var.o = -1;
                    xe3Var.n = -1;
                    xe3Var.l = -1;
                    xe3Var.m = -1;
                    return;
                }
                if (i4 == 3) {
                    xe3Var.q = i3;
                    xe3Var.o = -1;
                    xe3Var.n = -1;
                    xe3Var.l = -1;
                    xe3Var.m = -1;
                    return;
                }
                if (i4 != 4) {
                    throw new IllegalArgumentException("right to " + l(i4) + " undefined");
                }
                xe3Var.r = i3;
                xe3Var.o = -1;
                xe3Var.n = -1;
                xe3Var.l = -1;
                xe3Var.m = -1;
                return;
            case 6:
                if (i4 == 6) {
                    xe3Var.t = i3;
                    xe3Var.s = -1;
                    return;
                } else if (i4 == 7) {
                    xe3Var.s = i3;
                    xe3Var.t = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + l(i4) + " undefined");
                }
            case 7:
                if (i4 == 7) {
                    xe3Var.v = i3;
                    xe3Var.u = -1;
                    return;
                } else if (i4 == 6) {
                    xe3Var.u = i3;
                    xe3Var.v = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + l(i4) + " undefined");
                }
            default:
                throw new IllegalArgumentException(l(i2) + " to " + l(i4) + " unknown");
        }
    }

    public final we3 g(int i) {
        HashMap map = this.c;
        if (!map.containsKey(Integer.valueOf(i))) {
            map.put(Integer.valueOf(i), new we3());
        }
        return (we3) map.get(Integer.valueOf(i));
    }

    public final void h(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    we3 we3VarF = f(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        we3VarF.d.a = true;
                    }
                    this.c.put(Integer.valueOf(we3VarF.a), we3VarF);
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (XmlPullParserException e3) {
            e3.printStackTrace();
        }
    }
}
