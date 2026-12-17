package org.zadints.zadintsapi.validation.image;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class ValidImageValidator
        implements ConstraintValidator<ValidImage, MultipartFile> {

    private long maxSize;
    private int minWidth;
    private int minHeight;
    private int maxWidth;
    private int maxHeight;

    @Override
    public void initialize(ValidImage annotation) {
        this.maxSize = annotation.maxSize();
        this.minWidth = annotation.minWidth();
        this.minHeight = annotation.minHeight();
        this.maxWidth = annotation.maxWidth();
        this.maxHeight = annotation.maxHeight();
    }

    @Override
    public boolean isValid(
            MultipartFile file,
            ConstraintValidatorContext context
    ) {

        if (file == null) {
            return true;
        }

        if (file.isEmpty() || file.getSize() > maxSize) {
            return false;
        }

        try {
            BufferedImage image = ImageIO.read(file.getInputStream());

            if (image == null) {
                return false;
            }

            int width = image.getWidth();
            int height = image.getHeight();

            return width >= minWidth
                    && height >= minHeight
                    && width <= maxWidth
                    && height <= maxHeight;

        } catch (IOException e) {
            return false;
        }
    }
}
