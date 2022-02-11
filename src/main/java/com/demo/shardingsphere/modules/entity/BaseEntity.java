package com.demo.shardingsphere.modules.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;
import org.hibernate.Hibernate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import java.io.Serializable;
import java.util.Objects;

/**
 * @author Administrator
 */
@Getter
@Setter
@ToString
@MappedSuperclass
@JsonIgnoreProperties(value={"hibernateLazyInitializer"})
public abstract class BaseEntity implements Serializable {

	@Id
	@GenericGenerator(name = "snowflake", strategy = "com.demo.shardingsphere.common.SnowflakeIdGenerator")
	@GeneratedValue(generator = "snowflake")
	protected Long id;

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) {
			return false;
		}
		BaseEntity that = (BaseEntity) o;
		return id != null && Objects.equals(id, that.id);
	}

	@Override
	public int hashCode() {
		return getClass().hashCode();
	}

}
