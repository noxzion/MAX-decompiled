package defpackage;

import android.content.Context;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory;

/* loaded from: classes.dex */
public final class f93 implements n3b {
    public final k4f a;

    public f93(e93 e93Var) {
        this.a = e93Var;
    }

    @Override // defpackage.n3b
    public final m3b a(Context context, z23 z23Var, z4f z4fVar, c93 c93Var, e8c e8cVar) throws VideoFrameProcessingException {
        try {
            return ((n3b) PreviewingSingleInputVideoGraph$Factory.class.getConstructor(k4f.class).newInstance(this.a)).a(context, z23Var, z4fVar, c93Var, e8cVar);
        } catch (Exception e) {
            throw VideoFrameProcessingException.a(e);
        }
    }
}
