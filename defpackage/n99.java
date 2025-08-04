package defpackage;

import com.facebook.imagepipeline.nativecode.NativeJpegTranscoderFactory;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class n99 implements wr6 {
    public final int a;

    public n99(int i) {
        this.a = i;
    }

    public final vr6 a(lq6 lq6Var, boolean z) {
        int i = this.a;
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Boolean.TYPE;
            return ((wr6) NativeJpegTranscoderFactory.class.getConstructor(cls, cls2, cls2).newInstance(Integer.valueOf(i), Boolean.FALSE, Boolean.TRUE)).createImageTranscoder(lq6Var, z);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e2);
        } catch (IllegalArgumentException e3) {
            throw new RuntimeException("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e3);
        } catch (InstantiationException e4) {
            throw new RuntimeException("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e4);
        } catch (NoSuchMethodException e5) {
            throw new RuntimeException("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e5);
        } catch (SecurityException e6) {
            throw new RuntimeException("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e6);
        } catch (InvocationTargetException e7) {
            throw new RuntimeException("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e7);
        }
    }

    @Override // defpackage.wr6
    public final vr6 createImageTranscoder(lq6 lq6Var, boolean z) {
        vr6 vr6VarA = wx3.g ? a(lq6Var, z) : null;
        return vr6VarA == null ? new s93(z, this.a) : vr6VarA;
    }
}
