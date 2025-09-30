package com.theassay.wealthmax.advisorapp.enity;

import lombok.*;

import javax.persistence.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "notification_template_master")
public class NotificationTemplateEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "notification_id")
	private String notificationId;

	@Column(name = "notification_subject")
	private String notificationSubject;


    @Column(name = "notification_content", columnDefinition = "TEXT") // updated here
    private String notificationContent;

	@Column(name = "status")
	private String status;

	@Column(name = "created_by")
	private String createdBy;

	@Column(name = "createdDate")
	private String createdDate;

	@Column(name = "updated_by")
	private String updatedBy;

	@Column(name = "updated_date")
	private String updatedDate;

}
