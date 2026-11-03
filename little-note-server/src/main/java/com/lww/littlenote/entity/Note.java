package com.lww.littlenote.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.lww.db.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author lww
 * @since 2024-06-13
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class Note extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String title;

    private String content;

    private Long groupId;

    private Long userId;

    /**
     * 封面图片地址，对应表字段 cover_url。
     */
    private String coverUrl;

}
